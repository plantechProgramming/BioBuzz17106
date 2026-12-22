package org.firstinspires.ftc.teamcode.Tests.TeleOp;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.DashboardCanvas;
import org.firstinspires.ftc.teamcode.TeamOpMode;
import org.firstinspires.ftc.teamcode.subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.subsystems.PedroDriveTrain;

@TeleOp(group = "teleop tests")
public class DriveTest extends TeamOpMode {

    @Override
    protected void run() {
        DriveTrain driveTrain = new DriveTrain(components);

        while(opModeIsActive()){
            driveTrain.forward();
            driveTrain.updateTelemetry(telemetry);
            telemetry.update();
        }
    }

    @Override
    protected void end() {

    }
}
