package org.firstinspires.ftc.teamcode.auto.autos.paths;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import android.util.Pair;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Misc.Utils.Alliance;
import org.firstinspires.ftc.teamcode.Misc.Utils.PoseFunctions;

import java.util.ArrayList;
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
