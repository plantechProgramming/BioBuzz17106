package org.firstinspires.ftc.teamcode.auto.autos.blueAutos; // make sure this aligns with class location
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.auto.TeamAuto;

@Autonomous(name = "\uD83D\uDFE6 \uD83C\uDF38 leave", group = "Blue")
public class LeaveFlower extends TeamAuto {

    @Override
    public void postInit() {
        Alliance.set(Alliance.BLUE);
        flowerStart = true;
    }

    @Override
    public Command autoRoutine() {
        return sequential(
            follow(follower, path.get("flower start to park"))
        );
    }
}