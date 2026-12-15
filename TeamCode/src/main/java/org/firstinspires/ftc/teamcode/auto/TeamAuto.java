package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.skeletonarmy.marrow.prompts.OptionPrompt;
import com.skeletonarmy.marrow.prompts.Prompter;

import org.firstinspires.ftc.teamcode.Misc.DataSaving;
import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.TelemetryUtils;
import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.auto.autos.paths.Paths;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;

public abstract class TeamAuto extends TeamOpMode {
    protected AutoCommands command;
    protected Paths path;
    protected PedroDriveTrain pedroDriveTrain;
    protected boolean flowerStart;
    @Override
    public void run(){
        Scheduler.reset();
        path = new Paths();
        if(flowerStart){
            follower.setPose(path.points.get("flower start"));
        }
        else{
            follower.setPose(path.points.get("start"));
        }
        follower.update();
        pedroDriveTrain = new PedroDriveTrain(follower, components);
        command = new AutoCommands(follower, components);
        schedule(autoRoutine());
        while (opModeIsActive()) {
            TelemetryUtils.updateCertainTelemetries(telemetry, pedroDriveTrain);
            DataSaving.setEndPos(follower.pose());
//            schedule(command.periodic());

            Scheduler.execute();
            follower.update();
            telemetry.update();
        }
    }

    public abstract Command autoRoutine();
    @Override
    protected void end() {
//        System.out.println("auto loop time: " + Arrays.toString(extras.getHistogram()));
    }
    protected void initLoop(){
        prompter.run();
    }
    protected void onPromptsComplete() {
        Alliance.set(prompter.get("alliance"));
    }
}
