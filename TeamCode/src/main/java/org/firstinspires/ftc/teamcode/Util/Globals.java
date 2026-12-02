package org.firstinspires.ftc.teamcode.Util;
import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import org.firstinspires.ftc.teamcode.Enums.Alliance;

import java.security.PublicKey;

@Configurable
public class Globals {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    public static double INTAKE_POWER = 0.7;

    public static int REAPER_FLOWER = 1000;
    public static int REAPER_UP = 0;
    public static int TILTED_HIVE;
    public static int STAND_HIVE;
    public static int TARGET_VEL = 1000;
    public static final double MAX_VEL = 1240;
    public static final double MIN_VEL = 1140;
    public static int INTAKE_DIRECTION = 1;
    public static double BLUE_HIVE_X = 84;
    public static double START_X = 81.8;
    public static double START_Y = 9.5;
    public static double START_H = 90;

    //POSE
    public static final double STARTPOINTX = 84;
    public static final double STARTPOINTY = 130;
    public static final double SHOOTINGPOINTX = 84;
    public static final double SHOOTINGPOIINTY = 104;
    public static final double COLECTINGPOINTX = 137;
    public static final double COLECTINGPOINTY = 138;
    public static final double COLECTINGPOINTCONTROLX = 117.49;
    public static final double COLECTINGPOINTCONTROLY = 103.29;

    public static double shootWaitTime = 1000;



    //-28
    public static double BLUE_HIVE_Y = 81;
    public static Pose POSE_HIVE = new Pose(BLUE_HIVE_X, BLUE_HIVE_Y);
    public static Pose POSE_ROBOT = new Pose(START_X, START_Y, Math.toRadians(START_H));
    public static double RED_HIVE_X = 57;

    //+28
    public static double RED_HIVE_Y = 58;
//    public static double POLLEN_HOOD_MAX = 0;
//    public static double POLLEN_HOOD_MIN = 0.2;
//    public static double NECTAR_HOOD_MAX = 0.6;
//    public static double NECTAR_HOOD_MIN = 0.3;
    public static double PORTAPOLLENABERTO = -0.4;
    public static double PORTAPOLLENFECHADO = 0.2;
    public static double PORTANECTARABERTO = 0;
    public static double PORTANECTARFECHADO = 0;
//    public static double POLLEN_DOOR_MAX = 0.6;
//    public static double POLLEN_DOOR_MIN = -0.6;
//    public static double NECTAR_DOOR_MAX = 0;
//    public static double NECTAR_DOOR_MIN = -1;
    public static double HOOD_NECTAR_START = 0.25;
    public static double HOOD_POLLEN_START = 0.25;
    public static double HOOD_POLLEN_SHOOTING = 0.25;
    public static double HOOD_NECTAR_SHOOTING = 0.25;

    public static final double SLOPE = 5.31972;
    public static final double INTERCEPT =  795.0935;

    public static ShooterConfig POLLEN_SHOOTER = new ShooterConfig(
            null, 0.00059017857, 0, 0.085, 0.01, 0, 0, 0, 0
    );
    public static ShooterConfig NECTAR_SHOOTER = new ShooterConfig(
            null, 0.00045959595, 0, 0.09, 0.00035, 0, 0, 0, 0
    );
    public static Alliance alliance = Alliance.BLUE;
    public void setAlliance(Alliance a) {
        alliance = a;
    }
}