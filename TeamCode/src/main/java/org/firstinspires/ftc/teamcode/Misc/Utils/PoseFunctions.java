package org.firstinspires.ftc.teamcode.Misc.Utils;

import android.util.Pair;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Angle;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Misc.RobotPose;

public class PoseFunctions {

    RobotPose robotPose;

    public PoseFunctions(RobotPose robotPose){
        this.robotPose = robotPose;
    }

    public static final double LEN_FIELD = 360.172; // in cm
    public Pose2D goalPose = new Pose2D(DistanceUnit.CM,0,0,AngleUnit.DEGREES,0);
    public void updateGoal(){ // in official ftc cords
        System.out.println("updating goal");
        final Pose2D GOAL_POSE_POSITIVE_Y_X = new Pose2D(DistanceUnit.CM,38.5,34,AngleUnit.DEGREES,0);
        if(Alliance.get() == Alliance.RED){
            if(robotPose.xFTC() > 0)
                goalPose = mirrorY(GOAL_POSE_POSITIVE_Y_X);
            else
                goalPose = mirrorX(mirrorY(GOAL_POSE_POSITIVE_Y_X));
        }
        else{
            if(robotPose.xFTC() > 0)
                goalPose = GOAL_POSE_POSITIVE_Y_X;
            else
                goalPose = mirrorX(GOAL_POSE_POSITIVE_Y_X);
        }
    }

    public static Pose2D getTag(){ // in official ftc cords
        final double Y_TAG_OFFSET = 30;
        final double X_TAG_OFFSET = 35;
        if(Alliance.get() == Alliance.RED){
            return new Pose2D(DistanceUnit.CM,-LEN_FIELD/2+ X_TAG_OFFSET, LEN_FIELD/2- Y_TAG_OFFSET,AngleUnit.DEGREES,0);
        }
        else{
            return new Pose2D(DistanceUnit.CM,-LEN_FIELD/2+ X_TAG_OFFSET, -LEN_FIELD/2+ Y_TAG_OFFSET,AngleUnit.DEGREES,0);
        }
    }

    public Pair<Double, Double> getXYDiffToPoint(Pose2D point){
        double pointX = point.getX(DistanceUnit.CM);
        double pointY = point.getY(DistanceUnit.CM);
        return new Pair<>(pointX-robotPose.xFTC(), pointY-robotPose.yFTC());
    }
    public Pair<Double,Double> getXYdistToGoal(){
        return getXYDiffToPoint(goalPose);
    }
    public double getDistFromPoint(Pose2D point){
        return Math.hypot(getXYDiffToPoint(point).first, getXYDiffToPoint(point).second);
    }
    public double getDistFromGoal(){
        return Math.hypot(getXYdistToGoal().first,getXYdistToGoal().second);
    }

    public double getAngleFromPoint(Pose2D point){
        return Math.toDegrees(Math.atan2(getXYDiffToPoint(point).second, getXYDiffToPoint(point).first));
    }
    public double getAngleFromGoal(){
        double deg = Math.atan2(getXYdistToGoal().second, getXYdistToGoal().first);
        return Math.toDegrees(deg);
    }
    public static Pose2D subtractPoses(Pose2D pos1, Pose2D pos2){
        double subtractedX = pos1.getX(DistanceUnit.CM) - pos2.getX(DistanceUnit.CM);
        double subtractedY = pos1.getY(DistanceUnit.CM) - pos2.getY(DistanceUnit.CM);
        double subtractedHeading = AngleFunctions.getDiffBetweenAngles(pos1.getHeading(AngleUnit.DEGREES), pos2.getHeading(AngleUnit.DEGREES));
        return new Pose2D(DistanceUnit.CM, subtractedX, subtractedY, AngleUnit.DEGREES, subtractedHeading);
    }
    public static boolean poseThreshold(Pose2D pos1, Pose2D pos2, double xyThresh, double headingThresh) {
        Pose2D subtractedPose = subtractPoses(pos1, pos2);
        boolean xInThresh = Math.abs(subtractedPose.getX(DistanceUnit.CM)) < xyThresh;
        boolean yInThresh = Math.abs(subtractedPose.getY(DistanceUnit.CM)) < xyThresh;
        boolean headingInThresh = Math.abs(subtractedPose.getHeading(AngleUnit.DEGREES)) < headingThresh;
        return xInThresh && yInThresh && headingInThresh;
    }

    public static double disBetweenPoses(Pose2D pose1, Pose2D pose2){ // dis in cm, this function doesn't use the angle
        Pose2D subtractedPose = subtractPoses(pose1, pose2);
        return Math.hypot(subtractedPose.getX(DistanceUnit.CM), subtractedPose.getY(DistanceUnit.CM));
    }

    public static boolean areEqualPoses(Pose2D pose1, Pose2D pose2){
        return poseThreshold(pose1, pose2, 0.00001, 0.00001);
    }

    public static Pair<Double, Double> rotation2D(double x, double y, double deg){
        double rad = Math.toRadians(deg);
        return new Pair<>(x*Math.cos(rad)-y*Math.sin(rad), x*Math.sin(rad)+y*Math.cos(rad));
    }

    public static Pose2D pose3DToPose2D(Pose3D pose3D, AngleUnit angleUnit){
        DistanceUnit disUnit = pose3D.getPosition().unit;
        return new Pose2D(disUnit, pose3D.getPosition().x, pose3D.getPosition().y,
                angleUnit, pose3D.getOrientation().getYaw());
    }

    public static Pose2D poseToPose2D(Pose pose){
        return new Pose2D(DistanceUnit.INCH, 72 - pose.y(), pose.x() - 72,
                AngleUnit.RADIANS, Angle.normalizeSigned(pose.heading() + Math.PI / 2)); // pedro automatically normalises the heading to be between 0 - 2*Pi
    }
    public static Pose pose2DToPose(Pose2D pose2D){
        double xFtcInches = pose2D.getX(DistanceUnit.INCH);
        double yFtcInches = pose2D.getY(DistanceUnit.INCH);
        double headingFtcRad = pose2D.getHeading(AngleUnit.RADIANS);

        return new Pose(yFtcInches + 72, 72 - xFtcInches,
                headingFtcRad - Math.PI / 2); // pedro automatically normalises the heading to be between 0 - 2*Pi
    }
    public static Pose2D mirrorX(Pose2D p){
        return new Pose2D(DistanceUnit.CM, -p.getX(DistanceUnit.CM), p.getY(DistanceUnit.CM), AngleUnit.DEGREES, p.getHeading(AngleUnit.DEGREES));
    }
    public static Pose2D mirrorY(Pose2D p){
        return new Pose2D(DistanceUnit.CM, p.getX(DistanceUnit.CM), -p.getY(DistanceUnit.CM), AngleUnit.DEGREES, p.getHeading(AngleUnit.DEGREES));
    }

    public void updateTelemetry(Telemetry telemetry){
        TelemetryUtils.addTitle(telemetry, "starting pose functions telemetry");
        telemetry.addData("dis to goal", getDistFromGoal());
        telemetry.addData("angle to goal", getAngleFromGoal());
        telemetry.addData("goal pose ftc", goalPose);
        TelemetryUtils.addTitle(telemetry, "ending pose functions telemetry");
    }
    public static PoseFactory mirrorPoseFactoryToOtherAlliance(PoseFactory poseFactory){
        double halfFieldInch = DistanceUnit.INCH.fromCm(PoseFunctions.LEN_FIELD)/2;
        poseFactory = poseFactory.mirrorX(halfFieldInch);
        return poseFactory.mirrorY(halfFieldInch);
    }
}

