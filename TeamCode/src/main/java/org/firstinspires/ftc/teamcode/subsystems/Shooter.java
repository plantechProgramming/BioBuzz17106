package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Misc.GetVelocity;
import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.Utils.PIDFFController;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;
import org.firstinspires.ftc.teamcode.Misc.Utils.TelemetryUtils;

import java.util.function.Function;

@Config
@Configurable
public class Shooter {
    PoseFunctions poseFuncs;
    final double MAX_RPM = 6000;
    DcMotorEx shooterMotor;
    GetVelocity shooterVelocity;
    boolean isNectar;
    public static double pollenKP = 0.0024, pollenKI = 0, pollenKD = 0.2;
    public static double pollenKV = 0.000131, pollenKA = 0, pollenKS = 0.065;
    public static double nectarKP = 0.0016, nectarKI = 0, nectarKD = 0;
    public static double nectarKV = 0.000155, nectarKA = 0, nectarKS = 0.05;
    Function<Double, Double> interpolation;
    PIDFFController controller;
    public Shooter(Components components, boolean isNectar) {
        if(isNectar){
            shooterMotor = components.nectarMotor;
            controller = new PIDFFController(nectarKP, nectarKI, nectarKD, nectarKV, nectarKA, nectarKS);
            interpolation = dis -> 0.463441 * Math.pow(1.00146, dis);
        }
        else{
            shooterMotor = components.pollenMotor;
            controller = new PIDFFController(pollenKP, pollenKI, pollenKD, pollenKV, pollenKA, pollenKS);
            interpolation = dis -> -0.00000416667 * Math.pow(dis, 2) + 0.00204167 * dis + 0.345;
        }
        shooterVelocity = new GetVelocity(shooterMotor, 0.05);
        poseFuncs = components.poseFuncs;
        this.isNectar = isNectar;
    }
    double prevGivenMotorPower = 0;
    public void updateTelemetry(Telemetry telemetry){
        String shooterName = isNectar ? "nectar" : "pollen";
        TelemetryUtils.addTitle(telemetry, "staring " + shooterName + " shooter telemetry");
        TelemetryUtils.addDataWithStart(telemetry, shooterName, " cur vel", shooterVelocity.getRawVelocity());
        TelemetryUtils.addDataWithStart(telemetry, shooterName, " cur vel filtered", shooterVelocity.getVelocityFilter());
        TelemetryUtils.addDataWithStart(telemetry, shooterName, " wanted vel", wantedPow*MAX_RPM);
        TelemetryUtils.addDataWithStart(telemetry, shooterName, " pow", shooterMotor.getPower());
        if(Math.signum(shooterMotor.getPower()) != Math.signum(prevGivenMotorPower))
            telemetry.addLine(shooterName + " motor has changed direction, motor might be heating");
        TelemetryUtils.addDataWithStart(telemetry, shooterName, " pid vals ", controller);
        TelemetryUtils.addTitle(telemetry, "ending " + shooterName + " shooter telemetry");
        prevGivenMotorPower = shooterMotor.getPower();
    }
    double wantedPow = 0;
    boolean prevMore = false;
    boolean prevLess = false;
    double variablePow = 0;
    public double getVariableShoot(boolean more, boolean less, double jumps){
        if(more && !prevMore){
            variablePow += jumps;}
        else if(less && !prevLess){
            variablePow -= jumps;
        }
        if (variablePow >= 0.9){
            variablePow = 0.9;
        }
        prevLess = less;
        prevMore = more;
        return variablePow;
    }
    public Command out(){
        return setWantedPow(0.2);
    }
    private Command setPower(double pow, DcMotorEx motor){
        return instant(()->motor.setPower(pow));
    }
    public Command setWantedPow(double pow){
        return instant(() -> wantedPow = pow);
    }

    public Command periodic(){
        double currVel = shooterVelocity.getRawVelocity();
        double wantedVel = wantedPow*MAX_RPM;
        double output = controller.getOutputForVel(wantedVel, currVel);
        return setPower(output, shooterMotor);
    }

    public Command variableShoot(boolean more, boolean less, double jumps){
        return setWantedPow(getVariableShoot(more, less, jumps));
    }

    public double getInterpolation(double dis){
        return interpolation.apply(dis);
    }

    public double getInterpolationVariableShoot(boolean more, boolean less, double jumps) {
        return getInterpolation(poseFuncs.getDistFromGoal()) + getVariableShoot(more, less, jumps);
    }

    public Command interpolationVariableShoot(boolean more, boolean less, double jumps) {
        return setWantedPow(getInterpolationVariableShoot(more, less, jumps));
    }
}
