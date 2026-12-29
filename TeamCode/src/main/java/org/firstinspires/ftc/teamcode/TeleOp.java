package org.firstinspires.ftc.teamcode;


import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.Misc.DataSaving;
import org.firstinspires.ftc.teamcode.Misc.Utils.DashboardCanvas;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(group = "teleOp")
public class TeleOp extends TeamOpMode {

    @Override
    protected void run() {
        follower.setPose(DataSaving.getEndPos());
        follower.update();
            DriveTrain drivetrain = new DriveTrain(components);
        PedroDriveTrain pedroDriveTrain = new PedroDriveTrain(follower, components);
        AutoCommands commands = new AutoCommands(follower, components);
        while(opModeIsActive()){
            schedule(pedroDriveTrain.drive(gamepad1));
            if(gamepad1.left_bumper)
                schedule(pedroDriveTrain.turnToGoal());
            schedule(components.shooterPollen.interpolationVariableShoot(gamepad1.dpad_up, gamepad1.dpad_down, 0.005));
            drivetrain.updateTelemetry(telemetry);
            pedroDriveTrain.updateTelemetry(telemetry);
            components.shooterPollen.updateTelemetry(telemetry);
            components.poseFuncs.updateTelemetry(telemetry);
            new DashboardCanvas()
                    .addPreciseRobot(components.robotPose.ftc())
                    .draw();
            telemetry.addData("vel in dis 130", components.shooterPollen.getInterpolation(300));
            telemetry.update();
            schedule(commands.periodic());
            components.poseFuncs.updateGoal();
            Scheduler.execute();
            follower.update();
        }
    }

    @Override
    protected void end() {

    }
}
