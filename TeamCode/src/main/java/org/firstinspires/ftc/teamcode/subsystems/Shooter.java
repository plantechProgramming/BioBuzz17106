package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.ThermalEquilibrium.homeostasis.Controllers.Feedback.BasicPID;
import com.ThermalEquilibrium.homeostasis.Controllers.Feedforward.BasicFeedforward;
import com.ThermalEquilibrium.homeostasis.Parameters.FeedforwardCoefficients;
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

import java.util.function.Function;

@Config
@Configurable
public class Shooter {
    PoseFunctions poseFuncs;
    final double MAX_RPM = 6000;
    DcMotorEx shooterMotor;
    GetVelocity shooterVelocity;
    boolean isNectar;
    public static double pollenKP = 0.002, pollenKI = 0, pollenKD = 0;
    public static double pollenKV = 0.00014, pollenKA = 0, pollenKS = 0.065;
    public static double nectarKP = 0.0016, nectarKI = 0, nectarKD = 0;
    public static double nectarKV = 0.000155, nectarKA = 0, nectarKS = 0.05;
    private double kP, kI, kD;
    private double kV, kA, kS;
    Function<Double, Double> interpolation;
    BasicPID controllerPID;
    BasicFeedforward controllerFF;
    public Shooter(Components components, boolean isNectar) {
        if(isNectar){
            shooterMotor = components.nectarMotor;
            kP = nectarKP;
            kI = nectarKI;
            kD = nectarKD;
            kV = nectarKV;
            kA = nectarKA;
            kS = nectarKS;
            interpolation = dis -> 0.00000149018 * Math.pow(dis, 2) + 0.0000836022 * dis + 0.35805;
        }
        else{
            shooterMotor = components.pollenMotor;
            kP = pollenKP;
            kI = pollenKI;
            kD = pollenKD;
            kV = pollenKV;
            kA = pollenKA;
            kS = pollenKS;
            interpolation = dis -> -0.00000416667 * Math.pow(dis, 2) + 0.00204167 * dis + 0.345;
        }
        shooterVelocity = new GetVelocity(shooterMotor, 0.05);
        poseFuncs = new PoseFunctions(components.robotPose);
        this.isNectar = isNectar;
        PIDCoefficients PIDCoefficients = new PIDCoefficients(kP, kI, kD);
        controllerPID = new BasicPID(PIDCoefficients);
        FeedforwardCoefficients FFCoefficients = new FeedforwardCoefficients(kV, kA, kS);
        controllerFF = new BasicFeedforward(FFCoefficients);
    }
    double prevGivenMotorPower = 0;
    public void updateTelemetry(Telemetry telemetry){
        String shooterName = isNectar ? "nectar" : "pollen";
        TelemetryUtils.addTitle(telemetry, "staring " + shooterName + " shooter telemetry");
        telemetry.addData("cur vel " + shooterName, shooterVelocity.getRawVelocity());
        telemetry.addData("wanted vel " + shooterName, wantedPow*MAX_RPM);
        telemetry.addData("pow " + shooterName, shooterMotor.getPower());
        if(Math.signum(shooterMotor.getPower()) != Math.signum(prevGivenMotorPower))
            telemetry.addLine("motor has changed direction, motor might be heating");
        telemetry.addData("kP", kP);
        telemetry.addData("kI", kI);
        telemetry.addData("kD", kD);
        telemetry.addData("kV", kV);
        telemetry.addData("kA", kA);
        telemetry.addData("kS", kS);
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
        double output = controllerPID.calculate(wantedVel, currVel) + controllerFF.calculate(0, wantedVel, 0) + Math.signum(wantedVel)*kS;
        System.out.println("wanted vel: " + wantedVel + " curr vel: " + currVel + " output: " + output);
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
