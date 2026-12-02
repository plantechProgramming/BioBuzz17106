package org.firstinspires.ftc.teamcode;


import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.DashboardCanvas;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(group = "teleOp")
public class TeleOp extends TeamOpMode {

    @Override
    protected void run() {
        Alliance.set(Alliance.BLUE);
        follower.setPose(new Pose(72, 72, Math.toRadians(90)));
        DriveTrain drivetrain = new DriveTrain(components);
        PedroDriveTrain pedroDriveTrain = new PedroDriveTrain(follower);
        AutoCommands commands = new AutoCommands(follower, components);
        while(opModeIsActive()){
            schedule(pedroDriveTrain.drive(gamepad1));
            if(gamepad1.a)
                schedule(pedroDriveTrain.turnToGoal());
            drivetrain.updateTelemetry(telemetry);
            new DashboardCanvas()
                    .addPreciseRobot(components.robotPose.ftc());
            telemetry.addData("drive state", follower.mode());
            telemetry.addData("pedroPose", follower.pose());
            telemetry.update();
            schedule(commands.periodic());
            Scheduler.execute();
            follower.update();
        }
    }

    @Override
    protected void end() {

    }
}
