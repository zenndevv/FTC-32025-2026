package org.firstinspires.ftc.teamcode.manual;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

// the purpose of this class is to test out
// different movement + strafe + turning logic
// for the robot (since i have no clue how the original
// movement logic works)
// also uses linear movement
@TeleOp(name = "SimpleManualOpMode", group = "TeleOp")
public class SimpleManualOpMode2 extends LinearOpMode {

    private DcMotor frontLeft;
    private DcMotor frontRight;
    private DcMotor backLeft;
    private DcMotor backRight;
    private DcMotor spiralOuttake;
    private DcMotor intake;
    private DcMotor transfer;

    // Largest change in drive power per loop. Lower = smoother but slower to respond.
    private static final double MAX_STEP = 0.1;
    // The spiral outtake (shooter) starts at this power and runs the whole time the TeleOp is
    // active. Dpad up / down on gamepad 1 change it by POWER_STEP.
    private static final double START_OUTTAKE_POWER = 0.7;
    private static final double POWER_STEP = 0.1;
    // Stick values smaller than this are ignored (stick drift).
    private static final double DEADBAND = 0.05;

    @Override
    public void runOpMode() throws InterruptedException {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        spiralOuttake = hardwareMap.get(DcMotor.class, "spiralOuttake");
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(DcMotor.class, "transfer");

        // two motors on one of the sides (right) must be reversed
        // since the motors are facing opposite directions
        frontLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        backLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);

        // transfer and outtake (to be configured)
        spiralOuttake.setDirection(DcMotorSimple.Direction.FORWARD);
        transfer.setDirection(DcMotorSimple.Direction.REVERSE);

        // simple brake behavior
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // more simple brake behavior
        spiralOuttake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // set run mode to run without encoder
        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        // set run mode to run without encoder
        spiralOuttake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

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

            // x -> -1 = left, 1 = right
            // y -> -1 = up, 1 = down
            double forward = deadband_filter(-gamepad1.left_stick_y);
            double strafe = deadband_filter(gamepad1.left_stick_x);
            double turn = deadband_filter(gamepad1.right_stick_x); // right stick to rotate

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

            frontLeft.setPower(frontLeftPower / maxPower);
            frontRight.setPower(frontRightPower / maxPower);
            backLeft.setPower(backLeftPower / maxPower);
            backRight.setPower(backRightPower / maxPower);


            // left trigger -> intake + transfer
            if (gamepad1.left_trigger > 0.4)
            {
                intake.setPower(1);
                transfer.setPower(1);
            } else {
                intake.setPower(0);
                transfer.setPower(1);
            }

            // right trigger -> shooter
            if (gamepad1.right_trigger > 0.4)
            {
                // set spiral outtake power
                spiralOuttake.setPower(outtakePower);
            } else {
                spiralOuttake.setPower(0);
            }



            telemetry.addData("Drive", "Forward %.2f  Strafe %.2f  Turn %.2f",
                    forward, strafe, turn);
            telemetry.addData("Outtake Power", "%.2f", outtakePower);
            telemetry.update();
        }

        stopAllMotors();
    }

    // filters out deadband (micro movements)
    // then squares input - makes it so moving the stick halfway (0.5) only
    // sets the power to 0.25 (gives finer control over smaller movements)
    private double shape(double x) {
        double y = deadband_filter(x);
        return Math.copySign(y * y, y);
    }

    private double deadband_filter(double x)
    {
        if (Math.abs(x) <= DEADBAND) { return 0; }
        return x;
    }

    // Moves toward the target by at most maxStep per loop
    private double ramp(double target, double current, double maxStep) {
        return current + Math.max(-maxStep, Math.min(maxStep, target - current));
    }

    private void stopAllMotors() {
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);
        spiralOuttake.setPower(0);
        intake.setPower(0);
        transfer.setPower(0);
    }
}