package org.firstinspires.ftc.teamcode.auto.autos.redAutos;

import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.auto.TeamAuto;

@Autonomous(name = "leave", group = "Red")
public class Leave extends TeamAuto {
    @Override
    public void postInit() {
        flowerStart = false;
    }

    @Override
    public Command autoRoutine() {
        return sequential(
            follow(follower, path.get("start to park"))
        );
    }
}
