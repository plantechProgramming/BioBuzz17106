package org.firstinspires.ftc.teamcode.Tests.TeleOp;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Misc.GetVelocity;
import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

@TeleOp(group = "teleop tests", name = "shooter test")
public class shooterTest extends TeamOpMode {

    @Override
    protected void run() {
        AutoCommands commands = new AutoCommands(components);
        while(opModeIsActive()){
            schedule(components.shooterPollen.variableShoot(gamepad1.dpad_up, gamepad1.dpad_down, 0.005));
            components.shooterPollen.updateTelemetry(telemetry);
            telemetry.update();
            schedule(commands.periodic());
            Scheduler.execute();
        }
    }

    @Override
    protected void end() {

    }
}
