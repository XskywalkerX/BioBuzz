package org.firstinspires.ftc.teamcode.Systems.Subsystems;

import com.arcrobotics.ftclib.controller.PIDFController;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Enums.IntakeStates;
import org.firstinspires.ftc.teamcode.Systems.Robot;
import org.firstinspires.ftc.teamcode.Util.Globals;

@Configurable
public class IntakeSystem {
    public IntakeStates PS, CS;

    public static int tp = 0;
    public static double kp = 0, ki = 0, kd = 0;
    PIDFController reaperController = new PIDFController(kp, ki, kd, 0);
    ElapsedTime time = new ElapsedTime();

    public IntakeSystem() {
        CS = IntakeStates.INIT;
        PS = IntakeStates.INIT;
        time.reset();
    }

    public void update(Robot robot, Gamepad gamepad) {

        reaperController.setP(kp);
        reaperController.setI(ki);
        reaperController.setD(kd);

        robot.getReaper().setPower(reaperController.calculate(robot.getReaper().getCurrentPosition(), tp));

        switch (CS) {
            case INIT:
            case IDLE:
                robot.getIntake().setPower(0);
                setReaperTp(Globals.REAPER_UP);
                break;
            case CATCHING:
                robot.getIntake().setPower(Globals.INTAKE_DIRECTION * Globals.INTAKE_POWER);
                setReaperTp(Globals.REAPER_UP);
                break;
            case EJECTING:
                robot.getIntake().setPower(-Globals.INTAKE_DIRECTION * Globals.INTAKE_POWER);
                setReaperTp(Globals.REAPER_UP);
                break;
            case DRIVER:
                robot.getIntake().setPower((gamepad.right_trigger - gamepad.left_trigger) * Globals.INTAKE_POWER);

                if (gamepad.dpadDownWasPressed()) {
                    setReaperTp(Globals.REAPER_FLOWER);
                } else if(gamepad.dpadUpWasPressed()){
                    setReaperTp(Globals.REAPER_UP);
                }

                break;

            case FLOWER:
                robot.getIntake().setPower(Globals.INTAKE_DIRECTION * Globals.INTAKE_POWER);
                setReaperTp(Globals.REAPER_FLOWER);
                break;
        }
        PS = CS;
    }

    public void setIntakeState(IntakeStates s) {
        CS = s;
    }

    public void setReaperTp(int tp) {
        IntakeSystem.tp = tp;
    }

}