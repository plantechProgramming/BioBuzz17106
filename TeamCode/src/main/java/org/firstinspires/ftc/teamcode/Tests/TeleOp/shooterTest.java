package org.firstinspires.ftc.teamcode.Tests.TeleOp;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Misc.GetVelocity;
import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;

@TeleOp(group = "teleop tests", name = "shooter test")
public class shooterTest extends TeamOpMode {

    @Override
    protected void run() {
        AutoCommands commands = new AutoCommands(components);
        GetVelocity getVelocity = new GetVelocity(components.nectarShooter, 0.1, 8192);
        while(opModeIsActive()){
            components.pollenShooter.setPower(1);
            telemetry.addData("vel", getVelocity.getExternalVel());
//            schedule(components.shooter.variableShoot(gamepad1.dpad_up, gamepad1.dpad_down, 0.005));
//            components.shooter.updateTelemetry(telemetry);

            telemetry.update();
//            schedule(commands.periodic());
            Scheduler.execute();
        }
    }

    @Override
    protected void end() {

    }
}
