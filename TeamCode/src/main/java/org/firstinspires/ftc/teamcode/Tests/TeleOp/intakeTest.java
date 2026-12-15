package org.firstinspires.ftc.teamcode.Tests.TeleOp;


import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;

@TeleOp(group = "teleop tests",name = "motor test")
public class intakeTest extends TeamOpMode  {

    @Override
    protected void run() {

        while(opModeIsActive()){
            if(gamepad1.a){
                components.intakeMotor.setPower(0.5);
                components.inBetweenMotor.setPower(0.5);
            }else {
                components.intakeMotor.setPower(0);
                components.inBetweenMotor.setPower(0);
            }
            components.nectarShooter.setPower(gamepad1.right_trigger);
//            components.nectarShooter.setPower(-gamepad1.left_trigger);
        }
    }

    @Override
    protected void end() {

    }
}