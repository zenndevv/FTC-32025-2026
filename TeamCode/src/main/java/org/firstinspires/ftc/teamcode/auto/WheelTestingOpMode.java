package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.util.LinearOpModeBase;
import org.firstinspires.ftc.teamcode.util.SharedCode;

@Autonomous(name = "WheelTestingOpMode", group = "Auto")
public class WheelTestingOpMode extends LinearOpModeBase {
    @Override
    public void runOpMode()
    {
        waitForStart();

        if (opModeIsActive())
        {
            DcMotor frontLeftMotor = SharedCode.getFrontLeftMotor(this);
            DcMotor frontRightMotor = SharedCode.getFrontRightMotor(this);
            DcMotor backLeftMotor = SharedCode.getBackLeftMotor(this);
            DcMotor backRightMotor = SharedCode.getBackRightMotor(this);

            testMotor(frontLeftMotor, DcMotorSimple.Direction.REVERSE);
            testMotor(frontRightMotor, DcMotorSimple.Direction.REVERSE);
            testMotor(backLeftMotor, DcMotorSimple.Direction.FORWARD);
            testMotor(backRightMotor, DcMotorSimple.Direction.FORWARD);

            while (opModeIsActive()) {}
        }
    }

    private void testMotor(DcMotor motor, DcMotorSimple.Direction dir)
    {
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        motor.setDirection(dir);
        motor.setPower(0.2); // slow turn so you can actually tell direction
    }
}
