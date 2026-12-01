package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.util.LinearOpModeBase;
import org.firstinspires.ftc.teamcode.util.SharedCode;

@Autonomous(name = "LeaveOpMode", group = "Auto")
public class LeaveOpMode extends LinearOpModeBase {
    @Override
    public void runOpMode() throws InterruptedException {
        initAllMotors();
        setDefaultBrakeMode();
        setDefaultBrakeMode();
        setDefaultMotorDirections();

        if (opModeIsActive())
        {
            frontLeftMotor.setPower(0.5);
            frontRightMotor.setPower(-0.5);
            backLeftMotor.setPower(-0.5);
            backRightMotor.setPower(0.5);

            Thread.sleep(2 * 1000);

            SharedCode.stopMotors(this);
        }
    }
}
