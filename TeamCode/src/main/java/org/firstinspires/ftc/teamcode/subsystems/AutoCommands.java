package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.subsystems.Camera.Limelight;

public class AutoCommands{
    public Shooter shooterPollen, shooterNectar;
    public Intake intake;
    public Blockers blockers;
    Follower follower;
    Limelight limelight;
    PoseFunctions poseFuncs;

    public AutoCommands(Follower follower, Components components) {
        this(components);
        this.follower = follower;
        poseFuncs = components.poseFuncs;
    }

    public AutoCommands(Components components){
        shooterNectar = components.shooterNectar;
        shooterPollen = components.shooterPollen;
//        intake = new Intake();
        blockers = new Blockers(components);
        limelight = new Limelight(components);
    }
    private final double POW_JUMPS = 0.005;
    public Command varibleShootBoth(Gamepad gamepad1){
        return parallel(
                shooterNectar.variableShoot(gamepad1.dpad_up, gamepad1.dpad_down, POW_JUMPS),
                shooterPollen.variableShoot(gamepad1.dpad_up, gamepad1.dpad_down, POW_JUMPS)
        );
    }
    public Command variableInterpolationShootBoth(Gamepad gamepad1){
        return parallel(
                shooterNectar.interpolationVariableShoot(gamepad1.dpad_up, gamepad1.dpad_down, POW_JUMPS),
                shooterPollen.interpolationVariableShoot(gamepad1.dpad_up, gamepad1.dpad_down, POW_JUMPS)
        );
    }

    public void updateBothShooterTelemetry(Telemetry telemetry){
        shooterNectar.updateTelemetry(telemetry);
        shooterPollen.updateTelemetry(telemetry);
    }

    public Command periodic(){
        return parallel(
                shooterNectar.periodic(),
                shooterPollen.periodic()
        );
    }

//    private Command goToBlob(){
//        Pose targetArtifact;//        try{
//            targetArtifact = PoseFunctions.pose2DToPose(
//                            limelight.getBestPoseForPickup(PoseFunctions.poseToPose2D(follower.getPose())));
//        }
//        catch (NullPointerException e){
//            return null;
//        }
//        PathChain path = follower.pathBuilder()
//                .addPath(new BezierLine(follower.getPose(), targetArtifact))
//                .setTangentHeadingInterpolation()
//                .setTValueConstraint(0.5)
//                .build();
//
//        return intake(path);
//
//    }
//    Command goToArtifact = null;
//    public Command goToDetectedBlob(){
//        goToArtifact = null;
//        return sequential(
//                lazy(() -> infinite(() -> goToArtifact = goToBlob()).until(() -> goToArtifact != null)),
//                lazy(() -> goToArtifact)
//        );
//    }

//    public Command scoreDetectedBlob(Paths path){ // far score
//        return lazy(() -> score(follower.pathBuilder().addPath(new BezierLine(follower.getPose(), path.points.scorePoseFar))
//                        .setLinearHeadingInterpolation(follower.getHeading(), path.points.scorePoseFar.getHeading()).build()));
//    }

    public Command shoot(){
        return sequential(
                blockers.deactivateBoth(),
                intake.take()
        );
    }

    public Command take(){
        return parallel(
                blockers.activateBoth(),
                intake.take()
        );
    }

    public Command score(Path path){
        return sequential(
                follow(follower, path),
                shoot(),
                waitMs(900)
        );
    }

    public Command out(){ // including the shooter
        return parallel(
                blockers.deactivateBoth(),
                partialOut(),
                shooterPollen.out(),
                shooterNectar.out()
        );
    }

    public Command partialOut(){ // not including the shooter
        return parallel(
                intake.out()
        );
    }

    public Command stopIntake(){ // not including the shooter
        return parallel(
                intake.stop()
        );
    }
    public Command scoreWithDelay(Path path, double delay){
        return sequential(
                follow(follower, path),
                shoot(),
                waitMs(delay)
        );
    }

    public Command intake(Path grabPath){
        return sequential(
                take(),
                follow(follower, grabPath),
                stopIntake()
        );
    }

    public Command intakeAndShoot(Path grabAndShootPath){
        return sequential(
                take(),
                follow(follower, grabAndShootPath),
                shoot(),
                waitMs(1600)
        );
    }

    public Command startShooter(boolean far){
        int delay = 500;
        if(far){
            delay = 1200;
        }
        return sequential(
                waitMs(delay)
        );
    }

}


