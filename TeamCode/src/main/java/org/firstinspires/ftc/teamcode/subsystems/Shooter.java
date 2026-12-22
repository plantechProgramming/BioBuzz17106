package org.firstinspires.ftc.teamcode.subsystems;

import com.ThermalEquilibrium.homeostasis.Parameters.PIDCoefficients;
import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Misc.Components;
import org.firstinspires.ftc.teamcode.Misc.GetVelocity;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;

public abstract class Shooter {
    protected final double MAX_RPM = 6000;
    protected PoseFunctions poseFuncs;
    protected DcMotorEx shooter;
    protected GetVelocity shooterVelocity;
    protected double wantedPow = 0;
    public Shooter(Components components) {
        poseFuncs = new PoseFunctions(components.robotPose);
    }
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

}
