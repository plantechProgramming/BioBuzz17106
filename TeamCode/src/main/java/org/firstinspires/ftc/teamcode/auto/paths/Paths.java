package org.firstinspires.ftc.teamcode.auto.paths;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;

import java.util.HashMap;
import java.util.Map;

public class Paths {
    public Points points = new Points();
    private Map<String, Path> paths = new HashMap<>();

    public Paths(){
      if(Alliance.get() == Alliance.BLUE)
    points.poseFactory = PoseFunctions.mirrorPoseFactoryToOtherAlliance(points.poseFactory);
    points.setPoints();
    setPaths();
    }
    private void setPaths(){
        paths.put("start to park", curve(points.get("start"), points.get("control for garden park"), points.get("garden side park")).linear(points.get("start"), points.get("garden side park")));
        paths.put("flower start to park", curve(points.get("flower start"), points.get("control for park"), points.get("park")).linear(points.get("flower start"), points.get("park")));
    }

    public Path get(String pathName){
        return paths.get(pathName);
    }

}
