package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.parallel;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.PID;
import org.firstinspires.ftc.teamcode.Misc.RobotPose;
import org.firstinspires.ftc.teamcode.Misc.Utils.TelemetryUtils;

@Config
public class DriveTrain {
    private DcMotorEx BR, BL, FR, FL;
    public static double Kp = 0.034, Ki = 3e-9, Kd = 2.5, Kf = 0; // prev kp = 0.0325, ki = 0, kd = 2.1, kf=0
    private PID pid;
    private RobotPose robotPose;

    public DriveTrain(Components components) {
        this.BL = components.BL;
        this.BR = components.BR;
        this.FL = components.FL;
        this.FR = components.FR;
        this.robotPose = components.robotPose;
        pid = new PID(Kp, Ki, Kd, Kf);// prev GOOD p = 0.022, i = 0.00000001, d = 0.000001, f = 0
    }


    public Command drive(double y, double x, double rx, double botHeading, double slowRatio){ // bot heading in degrees
        // slowRatio [0,1] - output power multiplier
        botHeading = Math.toRadians(botHeading);

        // Rotate the movement direction counter to the bot's rotation
        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

        rotX *= 1.1;  // Counteract imperfect strafing

        // Denominator is the largest motor power (absolute value) or 1
        // This ensures all the powers maintain the same ratio,
        // but only if at least one is out of the range [-1, 1]
        double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
        double frontLeftPower = (rotY + rotX + rx) / denominator;
        double backLeftPower = (rotY - rotX + rx) / denominator;

        double frontRightPower = (rotY - rotX - rx) / denominator;// before - rotX
        double backRightPower = (rotY + rotX - rx) / denominator;// before + rotX

        return setPower(
                frontLeftPower * slowRatio,
                backLeftPower * slowRatio,
                frontRightPower * slowRatio,
                backRightPower * slowRatio
        );

    }
    
    public void stop(){
        FL.setPower(0);
        FR.setPower(0);
        BR.setPower(0);
        BL.setPower(0);
    }
    public void forward(){

        FL.setPower(1);
        FR.setPower(1);
        BR.setPower(1);
        BL.setPower(1);
    }
    double turnPow = 0;
    public Command turnToAngle(double wantedDeg, double curDeg) {

        double threshold = 0.55;
        turnPow = 0;
        pid.setWanted(wantedDeg);
//        if(Math.abs(utils.getDiffBetweenAngles(degrees, botAngleRaw)) > threshold){ // if not in threshold
        turnPow = pid.updateDeg(curDeg);
//        }
//        else{
//            power = 0;
//        }
        return turnWithPow(turnPow);
    }

    public Command setPower(double FLPow, double BLPow, double FRPow, double BRPow){
        return parallel(
                instant(()->FL.setPower(FLPow)),
                instant(()->BL.setPower(BLPow)),
                instant(()->FR.setPower(FRPow)),
                instant(()->BR.setPower(BRPow))
        );
    }
    public Command turnWithPow(double pow){
        return setPower(-pow, -pow, pow, pow);
    }

    public void setDriveToBrakeMode(){
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setDriveToFloatMode(){
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void updateTelemetry(Telemetry telemetry){
        TelemetryUtils.addTitle(telemetry, "starting drive telemetry");
        telemetry.addData("odo x", robotPose.xFTC());
        telemetry.addData("odo y", robotPose.yFTC());
        telemetry.addData("heading", robotPose.headingFTC());
        telemetry.addData("FL pow", FL.getPower());
        telemetry.addData("FR pow", FR.getPower());
        telemetry.addData("BL pow", BL.getPower());
        telemetry.addData("BR pow", BR.getPower());
        TelemetryUtils.addTitle(telemetry, "ending drive telemetry");
    }
}

