package org.firstinspires.ftc.teamcode.Misc.Utils;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.NectarShooter;

public class TelemetryUtils {
    public static void addTitle(Telemetry telemetry, String title){
        String dashes = "------------";
        telemetry.addLine(dashes + title + dashes);
    }

    public static void updateCertainTelemetries(Telemetry telemetry, PedroDriveTrain pedroDriveTrain){
        pedroDriveTrain.updateTelemetry(telemetry);
    }
    public static void updateCertainTelemetries(Telemetry telemetry, NectarShooter shooter, PedroDriveTrain pedroDriveTrain){
        updateCertainTelemetries(telemetry, pedroDriveTrain);
        shooter.updateTelemetry(telemetry);
    }
    public static void updateCertainTelemetries(Telemetry telemetry, DriveTrain drivetrain, NectarShooter shooter, PoseFunctions poseFunctions){
        drivetrain.updateTelemetry(telemetry);
        shooter.updateTelemetry(telemetry);
        poseFunctions.updateTelemetry(telemetry);
    }

    public static void updateCertainTelemetries(Telemetry telemetry, DriveTrain drivetrain, NectarShooter shooter, PoseFunctions poseFunctions, PedroDriveTrain pedroDriveTrain){
        updateCertainTelemetries(telemetry, drivetrain, shooter, poseFunctions);
        updateCertainTelemetries(telemetry, pedroDriveTrain);
    }
}
