package org.firstinspires.ftc.teamcode.util;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

// shared code designed for robot 32025
public class SharedCode {
    public static DcMotor getFrontLeftMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "frontLeft");
    }

    public static DcMotor getFrontRightMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "frontRight");
    }

    public static DcMotor getBackLeftMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "backLeft");
    }

    public static DcMotor getBackRightMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "backRight");
    }

    public static DcMotor getIntakeMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "intake");
    }

    public static DcMotor getTransferMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "tranfer");
    }

    public static DcMotor getOuttakeMotor(LinearOpMode self)
    {
        return self.hardwareMap.get(DcMotor.class, "spiralOuttake");
    }


    // only usable if we extend LinearOpModeBase over LinearOpMode
    public static void stopMotors(LinearOpModeBase self)
    {
        self.frontLeftMotor.setPower(0);
        self.frontRightMotor.setPower(0);
        self.backLeftMotor.setPower(0);
        self.backRightMotor.setPower(0);

//        self.intakeMotor.setPower(0);
//        self.transferMotor.setPower(0);
//        self.outtakeMotor.setPower(0);
    }

    public static double shape(double x)
    {
        if (Math.abs(x) <= 0.05) { return 0; }
        return x;
    }

    // squares and keeps sign
    public static double square(double x)
    {
        return Math.copySign(x * x, x);
    }

    public static double ramp(double target, double current, double maxStep)
    {
        return current + Math.max(-maxStep, Math.min(maxStep, target - current));
    }
}
