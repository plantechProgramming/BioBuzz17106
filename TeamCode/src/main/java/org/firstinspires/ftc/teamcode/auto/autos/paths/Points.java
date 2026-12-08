package org.firstinspires.ftc.teamcode.auto.autos.paths;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

import java.util.HashMap;
import java.util.Map;

public class Points {
    protected PoseFactory poseFactory = PoseFactory.degrees(); // .degrees meaning that pose's angle will be in deg
    private Map<String, Pose> points = new HashMap<>();
    public void setPoints(){ // blue points
        points.put("start", poseFactory.of(55.78, 7.3, 90));
        points.put("flower start", poseFactory.of(58.9522, 132.8789, 270));
        points.put("garden side park", poseFactory.of(13.6, 92.22, 90));
        points.put("park", poseFactory.of(13.24, 118.88, 270));
        points.put("control for park", poseFactory.of(60.8791, 118.2833, 0));
        points.put("control for garden park", poseFactory.of(21.73, 36.16, 0));
    }

    public Pose get(String pointName){
        return points.get(pointName);
    }

}