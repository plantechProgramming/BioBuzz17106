package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.ThermalEquilibrium.homeostasis.Controllers.Feedback.BasicPID;
import com.ThermalEquilibrium.homeostasis.Parameters.PIDCoefficients;
import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Misc.GetVelocity;
import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.Misc.Utils.TelemetryUtils;
@Config
@Configurable
public class Shooter {
    DcMotorEx pollenShooter, nectarShooter;
    GetVelocity shooterVelPollen, shooterVelNectar;
    PoseFunctions poseFuncs;
    double MAX_RPM = 6000;
    public Shooter(Components components) {
        pollenShooter = components.pollenShooter;
        nectarShooter = components.nectarShooter;
        shooterVelPollen = new GetVelocity(pollenShooter, 0.05);
        shooterVelNectar = new GetVelocity(nectarShooter, 0.05);
        poseFuncs = new PoseFunctions(components.robotPose);
    }

    public static double kP = 0.0004;
    public static double kI = 0;
    public static double kD = 0;

    PIDCoefficients coefficients = new PIDCoefficients(kP,kI,kD);
    BasicPID controllerPollen = new BasicPID(coefficients);
    BasicPID controllerNectar = new BasicPID(coefficients);

    public void updateTelemetry(Telemetry telemetry){
        TelemetryUtils.addTitle(telemetry, "staring shooter telemetry");
        telemetry.addData("cur v nectar", shooterVelNectar.getRawVelocity());
        telemetry.addData("cur v pollen", shooterVelPollen.getRawVelocity());
        telemetry.addData("wanted vel", wantedPow*MAX_RPM);
        TelemetryUtils.addTitle(telemetry, "ending shooter telemetry");
    }

    private Command setPower(double pow, DcMotorEx motor){
        return instant(()->motor.setPower(pow));
    }
    public Command setWantedPow(double pow){
        return instant(() -> wantedPow = pow);
    }

    public Command periodic(){
        double currNectarVel = shooterVelNectar.getRawVelocity();
        double currPollenVel = shooterVelPollen.getRawVelocity();
        double wantedVel = wantedPow*MAX_RPM;
        double outputNectar = controllerNectar.calculate(wantedVel, currNectarVel);
        double outputPollen = controllerPollen.calculate(wantedVel, currPollenVel);
        System.out.println("output nectar: " + outputNectar);
        System.out.println("output pollen: " + outputPollen);
        return setPower(outputNectar, nectarShooter)
                .with(setPower(outputPollen, pollenShooter));
    }


    public Command out(){
        return setWantedPow(0.2);
    }

    boolean prevMore = false;
    boolean prevLess = false;
    double wantedPow = 0;
    double variablePow = 0;
    public double getVariableShoot(boolean more, boolean less, double jumps){
        if(more && !prevMore){
            variablePow += jumps;}
        else if(less && !prevLess){
            variablePow -= jumps;
        }
        if (variablePow >= 0.7){
            variablePow = 0.7;
        }
        prevLess = less;
        prevMore = more;
        return variablePow;
    }

    public Command variableShoot(boolean more, boolean less, double jumps){
        return setWantedPow(getVariableShoot(more, less, jumps));
    }

    public double getInterpolation(double dis){
        return (0.00000149018 * Math.pow(dis, 2) + 0.0000836022 * dis + 0.35805);
    }

    public double getInterpolationVariableShoot(boolean more, boolean less, double jumps) {
        return getInterpolation(poseFuncs.getDistFromGoal()) + getVariableShoot(more, less, jumps);
    }

    public Command interpolationVariableShoot(boolean more, boolean less, double jumps) {
        return setWantedPow(getInterpolationVariableShoot(more, less, jumps));
    }
}
