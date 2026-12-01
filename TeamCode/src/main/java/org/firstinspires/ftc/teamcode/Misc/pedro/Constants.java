package org.firstinspires.ftc.teamcode.Misc.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("FL");
        c.frontRightName.set("FR");
        c.backLeftName.set("BL");
        c.backRightName.set("BR");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.manualBrakeMode.set(true);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(0.9768409428634043);
        c.yPodOffset.set(-3.5227482713113623);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3083593133049413);
                Controller secondaryTranslationalForward = Controller.proportional(0.11393052675357504);
                Controller primaryTranslationalLateral = Controller.proportional(0.39942854303317593);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14757817372352255);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017565370049834935));
                c.brake.set(Controller.proportionalFeedforward(0.014930564542359694));

                c.headingFeedback.set(Controller.proportional(5.412103085467991));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.042035446989005305, 0.008297833702454401));

                c.linearBrakeCoefficients.set(Matrix.diag(0.10024687113271681, 0.0555420469949964));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0011653257825553517, 0.0017314094759290953));

                c.maxAchievableForwardVelocity.set(61.8584663817539);
                c.maxAchievableStrafeVelocity.set(48.239962826019315);
                c.naturalForwardDeceleration.set(50.10306763108451);
                c.naturalStrafeDeceleration.set(79.03210978488295);
            }
    );
}