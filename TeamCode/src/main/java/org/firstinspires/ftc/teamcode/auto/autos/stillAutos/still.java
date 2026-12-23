package org.firstinspires.ftc.teamcode.auto.autos.stillAutos;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.auto.TeamAuto;


@Autonomous(name = "still", group = "still")
public class still extends TeamAuto {
    @Override
    public void postInit(){
        flowerStart = false;
    }

    @Override
    public Command autoRoutine() {
        return instant(() -> {});
    }
}
