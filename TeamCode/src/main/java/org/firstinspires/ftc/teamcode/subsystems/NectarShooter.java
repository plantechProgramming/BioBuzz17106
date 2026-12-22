package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.ThermalEquilibrium.homeostasis.Controllers.Feedback.BasicPID;
import com.ThermalEquilibrium.homeostasis.Parameters.PIDCoefficients;
import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Misc.GetVelocity;
import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.Misc.Utils.TelemetryUtils;
@Config
@Configurable
public class NectarShooter extends Shooter{
    public NectarShooter(Components components) {
        super(components);
        shooter = components.nectarShooter;
        shooterVelocity = new GetVelocity(shooter, 0.05);
    }
    public static double kP = 0.001, kI = 0, kD = 0;
    PIDCoefficients coefficients = new PIDCoefficients(kP,kI,kD);
    BasicPID controller = new BasicPID(coefficients);

    public void updateTelemetry(Telemetry telemetry){
        TelemetryUtils.addTitle(telemetry, "staring nectar shooter telemetry");
        telemetry.addData("cur v nectar", shooterVelNectar.getRawVelocity());
        telemetry.addData("wanted vel", wantedPow*MAX_RPM);
        TelemetryUtils.addTitle(telemetry, "ending nectar shooter telemetry");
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
        return setPower(outputNectar, nectarShooter)
                .with(setPower(outputPollen, pollenShooter));
    }

    public Command variableShoot(boolean more, boolean less, double jumps){
        return setWantedPow(getVariableShoot(more, less, jumps));
    }

    public double getInterpolationPollen(double dis){
        return (0.00000149018 * Math.pow(dis, 2) + 0.0000836022 * dis + 0.35805);
    }

    public double getInterpolationNectar(double dis){
        return (0.00000149018 * Math.pow(dis, 2) + 0.0000836022 * dis + 0.35805);
    }

    public double getInterpolationVariableShootPollen(boolean more, boolean less, double jumps) {
        return getInterpolationPollen(poseFuncs.getDistFromGoal()) + getVariableShoot(more, less, jumps);
    }
    public double getInterpolationVariableShootNectar(boolean more, boolean less, double jumps) {
        return getInterpolationNectar(poseFuncs.getDistFromGoal()) + getVariableShoot(more, less, jumps);
    }

    public Command interpolationVariableShoot(boolean more, boolean less, double jumps) {
        return setWantedPow(getInterpolationVariableShoot(more, less, jumps));
    }
}
