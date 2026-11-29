package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.util.LinearOpModeBase;
import org.firstinspires.ftc.teamcode.util.SharedCode;
import org.firstinspires.ftc.teamcode.util.SharedCode.*;

@TeleOp(name = "SquaredManualOpMode", group = "TeleOp")
public class SquaredManualOpMode extends LinearOpModeBase {


    private static final double MAX_STEP = 0.1;
    private static final double START_OUTTAKE_POWER = 0.7;
    private static final double POWER_STEP = 0.1;

    @Override
    public void runOpMode()
    {
        initMotors();
        setDefaultBrakeMode();
        setDefaultEncoderMode();

        // set motor directions (must change later to match robot)
        frontLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        backLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        // set motor directions (must change later to match robot)
        outtakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        transferMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        // telemetry
        telemetry.addLine("ready!");
        telemetry.update();

        waitForStart();

        double outtakePower = START_OUTTAKE_POWER;
        boolean lastDpadUp = false;
        boolean lastDpadDown = false;

        double lastForward = 0;
        double lastStrafe = 0;
        double lastTurn = 0;

        while (opModeIsActive()) {
            boolean dpadUp = gamepad1.dpad_up;
            boolean dpadDown = gamepad1.dpad_down;

            boolean shouldCycleUp = (dpadUp && !lastDpadUp);
            boolean shouldCycleDown = (dpadDown && !lastDpadDown);
            boolean powerIsNotAtLimit = (outtakePower != 0 && outtakePower != 1);

            // increase / decrease power if possible and dpad pressed
            if (shouldCycleUp && powerIsNotAtLimit)
            {
                outtakePower += POWER_STEP;
            }
            if (shouldCycleDown && powerIsNotAtLimit)
            {
                outtakePower -= POWER_STEP;
            }

            // we use lastDpadUp to prevent multiple inputs being registered
            // with one input
            lastDpadUp = dpadUp;
            lastDpadDown = dpadDown;

            double forward = SharedCode.ramp(
                    SharedCode.square(SharedCode.shape(-gamepad1.left_stick_y)),
                    lastForward,
                    MAX_STEP
            );

            double strafe = SharedCode.ramp(
                    SharedCode.square(SharedCode.shape(gamepad1.left_stick_x)),
                    lastStrafe,
                    MAX_STEP
            );

            double turn = SharedCode.ramp(
                    SharedCode.square(SharedCode.shape(gamepad1.right_stick_x)),
                    lastTurn,
                    MAX_STEP
            );


            lastForward = forward;
            lastStrafe = strafe;
            lastTurn = turn;

            double frontLeftPower = forward + strafe + turn;
            double frontRightPower = forward - strafe - turn;
            double backLeftPower = forward - strafe + turn;
            double backRightPower = forward + strafe - turn;

            double maxPower = Math.max(
                    1.0,
                    Math.max(
                            Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower)),
                            Math.max(Math.abs(backLeftPower), Math.abs(backRightPower))
                    )
            );

            frontLeftMotor.setPower(frontLeftPower / maxPower);
            frontRightMotor.setPower(frontRightPower / maxPower);
            backLeftMotor.setPower(backLeftPower / maxPower);
            backRightMotor.setPower(backRightPower / maxPower);

            // left trigger -> intake + transfer
            if (gamepad1.left_trigger >= 0.3)
            {
                intakeMotor.setPower(1);
                transferMotor.setPower(1);
            } else {
                intakeMotor.setPower(0);
                transferMotor.setPower(0);
            }

            // right trigger -> shooter
            if (gamepad1.right_trigger > 0.4)
            {
                // set outtake power
                outtakeMotor.setPower(outtakePower);
            } else {
                outtakeMotor.setPower(0);
            }

            telemetry.addData("Drive", "Forward %.2f  Strafe %.2f  Turn %.2f",
                    forward, strafe, turn);
            telemetry.addData("Outtake Power", "%.2f", outtakePower);
            telemetry.update();
        }

        SharedCode.stopMotors(this);
    }
}