package org.firstinspires.ftc.teamcode.Misc.Utils;


import androidx.annotation.NonNull;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.AutoCommands;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;

public class TelemetryUtils {
    public static void addTitle(Telemetry telemetry, String title){
        String dashes = "------------";
        telemetry.addLine(dashes + title + dashes);
    }

    public static <T> void addDataWithStart(Telemetry telemetry, String start, String name, T data){
        telemetry.addData(start + name, data);
    }

    public static void updateCertainTelemetries(Telemetry telemetry, PedroDriveTrain pedroDriveTrain){
        pedroDriveTrain.updateTelemetry(telemetry);
    }
    public static void updateCertainTelemetries(Telemetry telemetry, DriveTrain drivetrain, AutoCommands commands, PoseFunctions poseFunctions){
        drivetrain.updateTelemetry(telemetry);
        commands.updateBothShooterTelemetry(telemetry);
        poseFunctions.updateTelemetry(telemetry);
    }

    public static void updateCertainTelemetries(Telemetry telemetry, DriveTrain drivetrain, AutoCommands commands, PoseFunctions poseFunctions, PedroDriveTrain pedroDriveTrain){
        updateCertainTelemetries(telemetry, drivetrain, commands, poseFunctions);
        updateCertainTelemetries(telemetry, pedroDriveTrain);
    }
}
