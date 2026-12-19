package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Misc.Components;

public class Blockers {
    Servo nectarServo, pollenServo;
    public Blockers(Components components) {
        nectarServo = components.nectarServo;
        pollenServo = components.pollenServo;
    }

    public Command activateNectar(){
        return instant(() -> nectarServo.setPosition(1));
    }
    public Command activatePollen(){
        return instant(() -> pollenServo.setPosition(1));
    }
    public Command deactivateNectar(){
        return instant(() -> nectarServo.setPosition(0));
    }
    public Command deactivatePollen(){
        return instant(() -> pollenServo.setPosition(0));
    }
    public Command activateBoth(){
        return activatePollen().with(activateNectar());
    }
    public Command deactivateBoth(){
        return deactivatePollen().with(deactivateNectar());
    }
}
