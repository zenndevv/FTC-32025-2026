package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.util.LinearOpModeBase;

@Autonomous(name = "WheelTestingOpMode", group = "Autonomous")
public class WheelTestingOpMode extends LinearOpModeBase {
    @Override
    public void runOpMode()
    {
        initMotors();
        setDefaultBrakeMode();
        setDefaultEncoderMode();

        waitForStart();

        // just for now test frontLeft motor
        if (opModeIsActive())
        {
            testMotor(frontLeftMotor, DcMotorSimple.Direction.FORWARD);
        }
    }

    private void testMotor(DcMotor motor, DcMotorSimple.Direction dir)
    {
        motor.setDirection(dir);
        motor.setPower(0.05); // slow turn so you can actually tell direction
    }
}
