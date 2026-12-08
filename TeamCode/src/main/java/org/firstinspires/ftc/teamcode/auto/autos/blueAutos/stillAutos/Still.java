package org.firstinspires.ftc.teamcode.auto.autos.blueAutos.stillAutos;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.auto.TeamAuto;
import org.firstinspires.ftc.teamcode.auto.autos.paths.Paths;


@Autonomous(name = "\uD83D\uDFE6 still", group = "still")
public class Still extends TeamAuto {

    @Override
    public void postInit(){
        Alliance.set(Alliance.BLUE);
        flowerStart = false;
    }

    @Override
    public Command autoRoutine() {
        return instant(() -> {});
    }
}
