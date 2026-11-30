package org.firstinspires.ftc.teamcode.util;

import android.util.FloatProperty;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public abstract class LinearOpModeBase extends LinearOpMode {
    public DcMotor frontLeftMotor;
    public DcMotor frontRightMotor;
    public DcMotor backLeftMotor;
    public DcMotor backRightMotor;

    public DcMotor intakeMotor;
    public DcMotor outtakeMotor;
    public DcMotor transferMotor;

    public void initAllMotors()
    {
        frontLeftMotor = SharedCode.getFrontLeftMotor(this);
        frontRightMotor = SharedCode.getFrontRightMotor(this);
        backLeftMotor = SharedCode.getBackLeftMotor(this);
        backRightMotor = SharedCode.getBackRightMotor(this);

//        intakeMotor = SharedCode.getIntakeMotor(this);
//        outtakeMotor = SharedCode.getOuttakeMotor(this);
//        transferMotor = SharedCode.getTransferMotor(this);
    }

    public void setDefaultEncoderMode()
    {
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        outtakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        transferMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void setDefaultBrakeMode()
    {
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

//        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        outtakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        transferMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setDefaultMotorDirections()
    {
        frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        backRightMotor.setDirection(DcMotorSimple.Direction.FORWARD);

//        intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
//        outtakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
//        transferMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

}
