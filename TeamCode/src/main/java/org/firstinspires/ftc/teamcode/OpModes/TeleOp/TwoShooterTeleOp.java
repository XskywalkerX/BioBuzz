package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Enums.Alliance;
import org.firstinspires.ftc.teamcode.Enums.IntakeStates;
import org.firstinspires.ftc.teamcode.Enums.ShooterStates;
import org.firstinspires.ftc.teamcode.Systems.Robot;
import org.firstinspires.ftc.teamcode.Systems.Subsystems.IntakeSystem;
import org.firstinspires.ftc.teamcode.Systems.Subsystems.ShooterSystem;

import org.firstinspires.ftc.teamcode.Util.CSVData;
import org.firstinspires.ftc.teamcode.Util.Globals;

@Configurable
@TeleOp
public class TwoShooterTeleOp extends LinearOpMode {
    public static double kP = 0.05; // -0.05 pollen and -0.25
    Robot robot;
    ShooterSystem pollenShooter, nectarShooter;
    DcMotorEx Ceifador;
    IntakeSystem intakeSystem;
    ElapsedTime timer = new ElapsedTime();
    CSVData data, data_p;

    @Override
    public void runOpMode() throws InterruptedException {

        data = new CSVData("/sdcard/FIRST/nectar_regression.csv", telemetry);
        data_p = new CSVData("/sdcard/FIRST/pollen_regression.csv", telemetry);

        Ceifador = hardwareMap.get(DcMotorEx.class,"Ceifador");


        robot = new Robot(hardwareMap);
        intakeSystem = new IntakeSystem();
        Globals.NECTAR_SHOOTER.setShooter(robot.getNectarShooter());
        Globals.POLLEN_SHOOTER.setShooter(robot.getPollenShooter());
        pollenShooter = new ShooterSystem(Globals.POLLEN_SHOOTER);
        nectarShooter = new ShooterSystem(Globals.NECTAR_SHOOTER);

        telemetry = PanelsTelemetry.INSTANCE.getFtcTelemetry();

        robot.getFollower().setPose(Globals.POSE_ROBOT);

        waitForStart();

        while (opModeIsActive()) {

            timer.reset();

            robot.getFollower().update();

            if (gamepad1.cross) {
                robot.getFollower().manual(
                        -gamepad1.left_stick_y,
                        -gamepad1.left_stick_x,
                        (0 - robot.aim(Alliance.BLUE)) * kP);
            } else {
                robot.getFollower().manual(
                        -gamepad1.left_stick_y,
                        -gamepad1.left_stick_x,
                        (gamepad1.right_stick_x - gamepad1.right_stick_y));
            }


            double distance = Globals.NECTAR_SHOOTER.calculateHiveDistance(
                    robot.getFollower().pose()
            );


            telemetry.addData("TARGET SHOOTER VEL", Globals.TARGET_VEL);
            telemetry.addData("HIVE DISTANCE", distance);
            telemetry.addData("REAPER POSITION", robot.getReaper().getCurrentPosition());
            telemetry.addData("REAPER TARGET POSITION", IntakeSystem.tp);
            telemetry.addData("nectar Shooter Vel", Math.abs(robot.getNectarShooter().getVelocity()));
            telemetry.addData("pollen Shooter Vel", Math.abs(robot.getPollenShooter().getVelocity()));
            robot.debug(telemetry);

            if (gamepad1.circleWasPressed()) {
                data.addData("Distance", distance);
                data.addData("Nectar Velocity", robot.getNectarShooter().getVelocity());
                data.nextRow();
            }

            if (gamepad1.triangleWasPressed()) {
                data.addData("Distance", distance);
                data.addData("Pollen Velocity", robot.getPollenShooter().getVelocity());
                data.nextRow();
            }


            if (gamepad1.left_bumper) {
                pollenShooter.setShooterState(ShooterStates.SHOOTING);
            } else {
                pollenShooter.setShooterState(ShooterStates.IDLE);
            }

            if (gamepad1.right_bumper) {
                nectarShooter.setShooterState(ShooterStates.SHOOTING);
            } else {
                nectarShooter.setShooterState(ShooterStates.IDLE);
            }

            intakeSystem.setIntakeState(IntakeStates.DRIVER);

            nectarShooter.update(robot);
            pollenShooter.update(robot);

            intakeSystem.update(robot, gamepad1);
        }
    }
}
