package org.firstinspires.ftc.teamcode.Tests.TeleOp;


import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.Blockers;

@TeleOp(group = "teleop tests",name = "intake test")
public class intakeTest extends TeamOpMode  {

    @Override
    protected void run() {
        while(opModeIsActive()){
            if (gamepad1.a)
                components.intakeDown.setPower(0.3);
            else if (gamepad1.b)
                components.intakeUp.setPower(0.3);
            telemetry.update();
            Scheduler.execute();
        }
    }

    @Override
    protected void end() {

    }
}