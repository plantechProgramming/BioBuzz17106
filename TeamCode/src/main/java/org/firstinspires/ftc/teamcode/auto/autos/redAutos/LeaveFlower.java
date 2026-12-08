package org.firstinspires.ftc.teamcode.auto.autos.redAutos;

import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.auto.TeamAuto;

@Autonomous(name = "\uD83D\uDFE5 \uD83C\uDF38 leave", group = "Red")
public class LeaveFlower extends TeamAuto {
    @Override
    public void postInit() {
        Alliance.set(Alliance.RED);
        flowerStart = true;
    }

    @Override
    public Command autoRoutine() {
        return sequential(
            follow(follower, path.get("flower start to park"))
        );
    }
}
