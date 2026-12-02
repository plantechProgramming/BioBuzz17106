package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.pedro.PedroCommands.hold;

import com.pedropathing.api.Paths;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Misc.RobotPose;
import org.firstinspires.ftc.teamcode.Misc.Utils.AngleFunctions;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.Misc.Utils.TelemetryUtils;
import org.firstinspires.ftc.teamcode.Misc.pedro.Constants;

public class PedroDriveTrain {
    Follower follower;
    PoseFunctions poseFunctions;
    public PedroDriveTrain(Follower follower){
        this.follower = follower;
        poseFunctions = new PoseFunctions(new RobotPose(follower));
    }
    private DrivePowers getDrivePowers(Gamepad gamepad1){
        return ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                follower.pose().heading()
        );
    }
    public Command drive(Gamepad gamepad1){
        return instant(() -> ManualDrive.driveOrHold(follower, getDrivePowers(gamepad1)));
    }

    boolean stopAutoMove = false;
    boolean prevInput = false;
    public void pedroGoToPose(boolean input){
        if(!prevInput && input){
            if(!follower.following()){
                follower.follow(line(follower.pose(), new Pose(0, 0, 0)).linear(follower.pose().heading(), 0));
                stopAutoMove = true;
            }
            else if(stopAutoMove){
                follower.stop();
                stopAutoMove = false;
            }
        }
        prevInput = input;
    }
    public void updateTelemetry(Telemetry telemetry){
        TelemetryUtils.addTitle(telemetry, "starting Pedro telemetry");
        telemetry.addData("robot x", follower.pose().x()); // in inches
        telemetry.addData("robot y", follower.pose().y()); // in inches
        telemetry.addData("robot heading(degrees)", Math.toDegrees(follower.pose().heading())); // in deg
        telemetry.addData("state", follower.mode());
        TelemetryUtils.addTitle(telemetry, "ending Pedro telemetry");
    }

    public Command turnToAngle(double wantedDeg){ // in pedro cords
        Pose currPose = follower.pose();
        Pose wantedPose = new Pose(currPose.x(), currPose.y(), Math.toRadians(wantedDeg));
        System.out.println("wanted pose: " + wantedPose);
        return hold(follower, wantedPose);
    }

    public Command turnToGoal(){
        double wantedAngle = AngleFunctions.ftcToPedro(poseFunctions.getAngleFromGoal());
        System.out.println("wanted angle: " + wantedAngle);
        return turnToAngle(wantedAngle);
    }

}
