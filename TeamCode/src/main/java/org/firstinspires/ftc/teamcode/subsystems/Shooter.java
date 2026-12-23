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
public class Shooter {
    PoseFunctions poseFuncs;
    final double MAX_RPM = 6000;
    DcMotorEx shooterMotor;
    GetVelocity shooterVelocity;
    boolean isNectar;
    public static double pollenKP = 0.001, pollenKI = 0, pollenKD = 0;
    public static double nectarKP = 0.001, nectarKI = 0, nectarKD = 0;
    private double kP = 0, kI = 0, kD = 0;
    PIDCoefficients coefficients = new PIDCoefficients(kP,kI,kD);
    BasicPID controller = new BasicPID(coefficients);
    public Shooter(Components components, boolean isNectar) {
        if(isNectar){
            shooterMotor = components.nectarShooter;
            kP = nectarKP;
            kI = nectarKI;
            kD = nectarKD;
        }
        else{
            shooterMotor = components.pollenShooter;
            kP = pollenKP;
            kI = pollenKI;
            kD = pollenKD;
        }
        shooterVelocity = new GetVelocity(shooterMotor, 0.05);
        poseFuncs = new PoseFunctions(components.robotPose);
        this.isNectar = isNectar;
    }
    double prevGivenMotorPower = 0;
    public void updateTelemetry(Telemetry telemetry){
        if(isNectar)
            TelemetryUtils.addTitle(telemetry, "staring nectar shooter telemetry");
        else
            TelemetryUtils.addTitle(telemetry, "staring pollen shooter telemetry");
        telemetry.addData("cur v nectar", shooterVelocity.getRawVelocity());
        telemetry.addData("wanted vel", wantedPow*MAX_RPM);
        if(Math.signum(shooterMotor.getPower()) != Math.signum(prevGivenMotorPower))
            telemetry.addLine("\\u26A0\\uFE0F motor has changed direction, motor might be heating \\u26A0\\uFE0F");
        if(isNectar)
            TelemetryUtils.addTitle(telemetry, "ending nectar shooter telemetry");
        else
            TelemetryUtils.addTitle(telemetry, "ending pollen shooter telemetry");
        prevGivenMotorPower = shooterMotor.getPower();
    }
    protected double wantedPow = 0;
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
        double output = controller.calculate(wantedVel, currVel);
        return setPower(output, shooterMotor);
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
