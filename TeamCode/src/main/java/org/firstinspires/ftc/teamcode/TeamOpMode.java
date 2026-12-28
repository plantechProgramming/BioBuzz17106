package org.firstinspires.ftc.teamcode;

import android.speech.SpeechRecognizer;

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.skeletonarmy.marrow.prompts.OptionPrompt;
import com.skeletonarmy.marrow.prompts.Prompter;

import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.RobotPose;
import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.Misc.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;


public abstract class TeamOpMode extends LinearOpMode {
    protected Components components;
    protected Follower follower;
    protected RobotPose robotPose;
    private void initAll(){
        components.initDriveTrain();
        components.initIntake();
        components.initBlockers();
        components.initShooter();
        components.initDashboard();
        components.initLL();
    }

    protected Prompter prompter;
    private void initThings(){ // random things that need to be initialized here
        telemetry = new MultipleTelemetry(telemetry, components.dashboardTelemetry);
        prompter = new Prompter(telemetry, gamepad1, gamepad2);
        follower = Constants.create(hardwareMap);
        Scheduler.reset();
        follower.update();
        components.robotPose = new RobotPose(follower);
        this.robotPose = components.robotPose;
        components.poseFuncs = new PoseFunctions(robotPose);
        components.shooterNectar = new Shooter(components, true);
        components.shooterPollen = new Shooter(components, false);
        prompter.prompt("alliance", new OptionPrompt<>("Select Alliance", Alliance.RED, Alliance.BLUE))
                .showSummary()
                .onComplete(this::onPromptsComplete);

    }
    @Override
    public void runOpMode() throws InterruptedException  {
        components = new Components(hardwareMap);
        initAll();
        initThings();
        postInit();
        while (opModeInInit()){
            initLoop();
        }
        waitForStart();

        if (opModeIsActive()) {
            run();
        }

        end();
    }

    protected void postInit() {

    }
    protected void initLoop() {

    }
    protected void onPromptsComplete() {

    }
    protected abstract void run();

    protected abstract void end();
}

