package org.firstinspires.ftc.teamcode.auto.autos.stillAutos;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.auto.TeamAuto;


@Autonomous(name = "\uD83C\uDF38 still", group = "still")
public class StillFlower extends TeamAuto {
    @Override
    public void postInit(){
        flowerStart = true;
    }

    @Override
    public Command autoRoutine() {
        return instant(() -> {});
    }
}
