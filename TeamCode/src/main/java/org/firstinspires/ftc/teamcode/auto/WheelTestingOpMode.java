package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous(name = "WheelTestingOpMode", group = "Autonomous")
public class WheelTestingOpMode extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException
    {
        DcMotor frontLeftMotor = hardwareMap.get(DcMotor.class, "frontLeft");
        DcMotor backLeftMotor = hardwareMap.get(DcMotor.class, "backLeft");
        DcMotor frontRightMotor = hardwareMap.get(DcMotor.class, "frontRight");
        DcMotor backRightMotor = hardwareMap.get(DcMotor.class, "backRight");

        DcMotor spiralOuttakeMotor = hardwareMap.get(DcMotor.class, "spiralOuttake");
        DcMotor intakeMotor = hardwareMap.get(DcMotor.class, "intake");
        DcMotor transferMotor = hardwareMap.get(DcMotor.class, "transfer");

        waitForStart();

        // just for now test frontLeft motor
        if (opModeIsActive())
        {
            initTestedMotor(frontLeftMotor, DcMotorSimple.Direction.FORWARD);
        }
    }

    private void initTestedMotor(DcMotor motor, DcMotorSimple.Direction dir)
    {
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        motor.setDirection(dir);

        motor.setPower(0.05); // slow turn so you can actually tell direction
    }
}
