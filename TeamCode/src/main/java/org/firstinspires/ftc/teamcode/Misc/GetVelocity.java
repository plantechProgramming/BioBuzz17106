package org.firstinspires.ftc.teamcode.Misc;


import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Misc.Utils.filters.LowPass;

public class GetVelocity {
    DcMotorEx motor;
    int ticksPerRevolution = 28;

    LowPass lowPass;
    ElapsedTime timer = new ElapsedTime();
    public GetVelocity(DcMotorEx motor, double alpha) {
        this.motor = motor;
        lowPass = new LowPass(alpha);
    }
    public GetVelocity(DcMotorEx motor, double alpha, int ticksPerRevolution) {
        this.motor = motor;
        lowPass = new LowPass(alpha);
        this.ticksPerRevolution = ticksPerRevolution;
    }


    public double getRawVelocity() {
        double tickVelocity = motor.getVelocity()*60; // in ticks/min.
        double velocity = (tickVelocity) / ticksPerRevolution;
        lowPass.update(velocity);
        return velocity;
    }
    long lastPosition = 0;
    double lastTime = 0;
    double lastVelocity = 0;
    boolean firstRun = true;

    public double getExternalVel() {
        long currentPosition = motor.getCurrentPosition();
        double time = timer.seconds();

        if (firstRun) {
            lastPosition = currentPosition;
            lastTime = time;
            firstRun = false;
            return 0.0;
        }

        double deltaTime = time - lastTime;

        if (deltaTime >= 0.02) {
            long deltaTicks = currentPosition - lastPosition;
            double ticksPerSecond = deltaTicks / deltaTime;
            double rpm = (ticksPerSecond / ticksPerRevolution) * 60.0;

            lastPosition = currentPosition;
            lastTime = time;
            lastVelocity = rpm;
        }

        return lastVelocity;
    }


    public double getVelocityFilter(){
        getRawVelocity();
        return lowPass.get();
    }
}
