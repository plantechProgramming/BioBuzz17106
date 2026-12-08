package org.firstinspires.ftc.teamcode.auto.autos.blueAutos; // make sure this aligns with class location
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.auto.TeamAuto;

@Autonomous(name = "\uD83D\uDFE6 leave", group = "Blue")
public class Leave extends TeamAuto {

    @Override
    public void postInit() {
        Alliance.set(Alliance.BLUE);
        flowerStart = false;
    }

    @Override
    public Command autoRoutine() {
        return sequential(
            follow(follower, path.get("start to park"))
        );
    }
}