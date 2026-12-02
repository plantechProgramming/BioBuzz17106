package org.firstinspires.ftc.teamcode.Misc.Utils;

import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

public class TelemetryUtils {
    public static void addTitle(Telemetry telemetry, String title){
        String dashes = "------------";
        telemetry.addLine(dashes + title + dashes);
    }

    public static void updateCertainTelemetries(Telemetry telemetry, Follower follower)
    {
        PedroDriveTrain pedroDriveTrain = new PedroDriveTrain(follower);
        pedroDriveTrain.updateTelemetry(telemetry);
    }
    public static void updateCertainTelemetries(Telemetry telemetry, Follower follower, Shooter shooter){
        updateCertainTelemetries(telemetry, follower);
        shooter.updateTelemetry(telemetry);
    }
    public static void updateCertainTelemetries(Telemetry telemetry, DriveTrain drivetrain, Shooter shooter, PoseFunctions poseFunctions){
        drivetrain.updateTelemetry(telemetry);
        shooter.updateTelemetry(telemetry);
        poseFunctions.updateTelemetry(telemetry);
    }

    public static void updateCertainTelemetries(Telemetry telemetry, DriveTrain drivetrain, Shooter shooter, PoseFunctions poseFunctions, Follower follower){
        updateCertainTelemetries(telemetry, drivetrain, shooter, poseFunctions);
        updateCertainTelemetries(telemetry, follower);
    }
}
