package org.firstinspires.ftc.teamcode.Tests.TeleOp;


import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.Blockers;
import org.firstinspires.ftc.teamcode.subsystems.Intake;

@TeleOp(group = "teleop tests",name = "intake test")
public class intakeTest extends TeamOpMode  {

    @Override
    protected void run() {
        Intake intake = new Intake(components);
        Blockers blockers = new Blockers(components);
        while(opModeIsActive()){
            if (gamepad1.a)
                schedule(blockers.activateBoth());
            else if(gamepad1.b)
                schedule(blockers.deactivateBoth());
            telemetry.update();
            Scheduler.execute();
        }
    }

    @Override
    protected void end() {

    }
}