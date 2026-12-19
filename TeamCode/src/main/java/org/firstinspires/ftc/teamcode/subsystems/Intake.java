package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.groups.Groups.parallel;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Misc.Components;

public class Intake {
    DcMotorEx intakeUp, intakeDown;
    double STOP_POWER = 0;
    double OUT_POWER = -1;
    double IN_POWER = 1;

    public Intake(Components components) {
        intakeUp = components.intakeUp;
        intakeDown = components.intakeDown;
    }

    public Command take(){
        return setPower(IN_POWER);
    }
    public Command out(){
        return setPower(OUT_POWER);
    }
    public Command stop(){
        return setPower(STOP_POWER);
    }

    public Command setPower(double pow){
        return parallel(
                Commands.instant(()->intakeDown.setPower(pow)),
                Commands.instant(()->intakeUp.setPower(pow))
        );
    }
}
