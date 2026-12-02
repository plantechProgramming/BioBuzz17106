package org.firstinspires.ftc.teamcode.Misc;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Misc.Utils.filters.LowPass;

public class GetVelocity {
    DcMotorEx motor;
    int ticksPerRevolution = 28;

    LowPass lowPass;
    public GetVelocity(DcMotorEx motor, double alpha) {
        this.motor = motor;
        lowPass = new LowPass(alpha);
    }
    public GetVelocity(DcMotorEx motor, double alpha, int ticksPerRevolution) {
        this.motor = motor;
        lowPass = new LowPass(alpha);
        this.ticksPerRevolution = ticksPerRevolution;
    }

    private final int MILLISECONDS_TO_MINUTE = 60000;

    public double getRawVelocity() {
        double tickVelocity = motor.getVelocity()/1000; // in ticks/ms
        double velocity = (tickVelocity * MILLISECONDS_TO_MINUTE) / ticksPerRevolution;
        lowPass.update(velocity);
        return velocity;
    }

    public double getVelocityFilter(){
        getRawVelocity();
        return lowPass.get();
    }
}
