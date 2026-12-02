package org.firstinspires.ftc.teamcode.OpModes.Auto;


import static org.firstinspires.ftc.teamcode.Util.Globals.COLECTINGPOINTCONTROLX;
import static org.firstinspires.ftc.teamcode.Util.Globals.COLECTINGPOINTCONTROLY;
import static org.firstinspires.ftc.teamcode.Util.Globals.COLECTINGPOINTX;
import static org.firstinspires.ftc.teamcode.Util.Globals.COLECTINGPOINTY;
import static org.firstinspires.ftc.teamcode.Util.Globals.POSE_ROBOT;
import static org.firstinspires.ftc.teamcode.Util.Globals.SHOOTINGPOIINTY;
import static org.firstinspires.ftc.teamcode.Util.Globals.SHOOTINGPOINTX;
import static org.firstinspires.ftc.teamcode.Util.Globals.STARTPOINTX;
import static org.firstinspires.ftc.teamcode.Util.Globals.STARTPOINTY;
import static org.firstinspires.ftc.teamcode.Util.Globals.shootWaitTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Enums.IntakeStates;
import org.firstinspires.ftc.teamcode.Enums.ShooterStates;
import org.firstinspires.ftc.teamcode.Systems.Robot;
import org.firstinspires.ftc.teamcode.Systems.Subsystems.IntakeSystem;
import org.firstinspires.ftc.teamcode.Systems.Subsystems.ShooterSystem;
import org.firstinspires.ftc.teamcode.Util.Globals;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
public class AutoPollenBlue extends LinearOpMode {
    private Follower follower;
    ShooterSystem pollenShooter;
    Robot robot;
    IntakeSystem intakeSystem;
    Telemetry telemetry;

    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose StartPose = poseFactory.of(-STARTPOINTX, -STARTPOINTY, 90);
    private final Pose ShootPose = poseFactory.of(-SHOOTINGPOINTX,-SHOOTINGPOIINTY, 90);
    private final Pose CollectPose = poseFactory.of(-COLECTINGPOINTX, -COLECTINGPOINTY, 90);
    private final Pose CollectControlPose = poseFactory.of(-COLECTINGPOINTCONTROLX, -COLECTINGPOINTCONTROLY, 0);



    private Command BlueRountine(){
        return sequential(
                follow(follower, startToShooting()),
               instant(() -> pollenShooter.setShooterState(ShooterStates.SHOOTING)),
               waitMs(shootWaitTime),
                instant(() -> pollenShooter.setShooterState(ShooterStates.IDLE)),
                instant(() -> intakeSystem.setIntakeState(IntakeStates.CATCHING)),
                follow(follower, shootingToCollect()),
                waitMs(1000),
                instant(()-> intakeSystem.setIntakeState(IntakeStates.IDLE)),
                follow(follower, collectToShooting()),
                instant(()-> pollenShooter.setShooterState(ShooterStates.SHOOTING)),
                waitMs(shootWaitTime),
                instant(() ->pollenShooter.setShooterState(ShooterStates.IDLE)),
                follow(follower, ShootingToPark()));
    }

    @Override
    public void runOpMode() throws InterruptedException {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        robot = new Robot(hardwareMap);
        follower.setPose(StartPose);
        follower.update();

        intakeSystem = new IntakeSystem();
        Globals.POLLEN_SHOOTER.setShooter(robot.getPollenShooter());
        pollenShooter = new ShooterSystem(Globals.POLLEN_SHOOTER);

        robot.getFollower().setPose(POSE_ROBOT);


        waitForStart();
        schedule(BlueRountine());
        while (opModeIsActive()){
            follower.update();
            Scheduler.execute();
            pollenShooter.update(robot);
        }

    }
    public Path startToShooting(){
        return Paths.line(StartPose, ShootPose).linear(StartPose, ShootPose);
    }
    public Path shootingToCollect(){
        return curve(ShootPose, CollectControlPose, CollectPose).linear(ShootPose, CollectPose);
    }
    public Path collectToShooting(){
        return line(CollectPose, ShootPose).linear(CollectPose, ShootPose);
    }
    public Path ShootingToPark(){
        return line(ShootPose, StartPose).linear(ShootPose, StartPose);
    }


}
