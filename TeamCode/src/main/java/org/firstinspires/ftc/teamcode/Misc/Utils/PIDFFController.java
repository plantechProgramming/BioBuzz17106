package org.firstinspires.ftc.teamcode.Misc.Utils;

import com.ThermalEquilibrium.homeostasis.Controllers.Feedback.BasicPID;
import com.ThermalEquilibrium.homeostasis.Controllers.Feedforward.BasicFeedforward;
import com.ThermalEquilibrium.homeostasis.Parameters.FeedforwardCoefficients;
import com.ThermalEquilibrium.homeostasis.Parameters.PIDCoefficients;

public class PIDFFController {
    double kP, kI, kD;
    double kV, kA, kS;
    public PIDFFController(double kP, double kI, double kD, double kV, double kA, double kS){
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kV = kV;
        this.kA = kA;
        this.kS = kS;
    }

    public BasicPID getPIDController(){
        return new BasicPID(new PIDCoefficients(kP, kI, kD));
    }
    public BasicFeedforward getFFController(){
        return new BasicFeedforward(new FeedforwardCoefficients(kV, kA, kS));
    }

    public double getOutputForVel(double wanted, double curr){
        double PIDOutput = getPIDController().calculate(wanted, curr);
        double FFOutput = getFFController().calculate(0, wanted, 0);
        double KsOutput = Math.signum(wanted)*kS;
        return PIDOutput + FFOutput + KsOutput;
    }

    @Override
    public String toString(){
        return "PID:  Kp: " + kP + " Ki: " + kI + " Kd: " + kD + "FF:  Kv: " + kV + " Ka: " + kA + " Ks: " + kS;
    }
}
