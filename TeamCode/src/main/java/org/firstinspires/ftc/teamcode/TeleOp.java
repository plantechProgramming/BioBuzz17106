package org.firstinspires.ftc.teamcode;


import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.lazy;
import static com.pedropathing.ivy.groups.Groups.parallel;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.DashboardCanvas;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(group = "teleOp")
public class TeleOp extends TeamOpMode {

    @Override
    protected void run() {
        Alliance.set(Alliance.RED);
        follower.setPose(new Pose(70.75, 70.75, Math.toRadians(0)));
        follower.update();
        DriveTrain drivetrain = new DriveTrain(components);
        PedroDriveTrain pedroDriveTrain = new PedroDriveTrain(follower, components);
        AutoCommands commands = new AutoCommands(follower, components);
        while(opModeIsActive()){
            schedule(pedroDriveTrain.drive(gamepad1));
            if(gamepad1.left_bumper)
                schedule(pedroDriveTrain.turnToGoal());
            drivetrain.updateTelemetry(telemetry);
            pedroDriveTrain.updateTelemetry(telemetry);
            components.poseFuncs.updateTelemetry(telemetry);
            new DashboardCanvas()
                    .addPreciseRobot(components.robotPose.ftc())
                    .draw();
            telemetry.update();
            schedule(commands.periodic());
            components.poseFuncs.updateGoal();
            System.out.println("goal pose " + components.poseFuncs.goalPose);
            Scheduler.execute();
            follower.update();
        }
    }

    @Override
    protected void end() {

    }
}
