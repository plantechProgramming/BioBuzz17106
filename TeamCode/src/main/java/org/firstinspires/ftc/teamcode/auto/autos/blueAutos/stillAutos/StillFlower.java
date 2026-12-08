package org.firstinspires.ftc.teamcode.auto.autos.blueAutos.stillAutos;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.auto.TeamAuto;


@Autonomous(name = "\uD83D\uDFE6 \uD83C\uDF38 still", group = "still")
public class StillFlower extends TeamAuto {

    @Override
    public void postInit(){
        Alliance.set(Alliance.BLUE);
        flowerStart = true;
    }

    @Override
    public Command autoRoutine() {
        return instant(() -> {});
    }
}
