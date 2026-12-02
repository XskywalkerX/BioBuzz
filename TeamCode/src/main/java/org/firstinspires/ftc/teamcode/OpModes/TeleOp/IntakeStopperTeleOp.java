package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;

@TeleOp(name = "Intake Stopper TeleOpered", group = "test")
public class IntakeStopperTeleOp extends OpMode {

    private static final String BEAM_NAME = "BeamSensor";
    private static final String INTAKE_NAME = "intake";
    private static final int BALL_LIMIT = 4;
    private DigitalChannel beamBreaker;
    private DcMotor intake;
    private int ballsDetected;
    private boolean previousBeamBroken;
    private boolean previousEjectButton;
    private boolean intakeStopped;

    @Override
    public void init() {
        beamBreaker = hardwareMap.get(DigitalChannel.class, BEAM_NAME);
        beamBreaker.setMode(DigitalChannel.Mode.INPUT);
        intake = hardwareMap.get(DcMotor.class, INTAKE_NAME);

        telemetry.addLine("Right trigger: intake forward");
        telemetry.addLine("Left trigger: intake reverse");
        telemetry.addLine("B: reset the ball count and resume intake");
        telemetry.update();
    }

    @Override
    public void loop() {
        // Typical break-beam sensors read LOW while the beam is blocked.
        boolean beamBroken = !beamBreaker.getState();
        if (beamBroken && !previousBeamBroken && !intakeStopped) {
            ballsDetected++;
            if (ballsDetected >= BALL_LIMIT) {
                intakeStopped = true;

            }
        }
        previousBeamBroken = beamBroken;

        // Reset once per button press so holding B does not repeatedly reset.
        boolean ejectButton = gamepad1.b;
        if (ejectButton && !previousEjectButton) {
            ballsDetected = 0;
            intakeStopped = false;
        }
        previousEjectButton = ejectButton;

        double requestedPower = gamepad1.right_trigger > 0.1
                ? gamepad1.right_trigger
                : (gamepad1.left_trigger > 0.1 ? -gamepad1.left_trigger : 0.0);
        intake.setPower(intakeStopped ? 0.0 : requestedPower);

        telemetry.addData("Beam", beamBroken ? "BLOCKED" : "CLEAR");
        telemetry.addData("Balls", "%d / %d", ballsDetected, BALL_LIMIT);
        telemetry.addData("Intake", intakeStopped ? "STOPPED - press B to resume" : "READY");
        telemetry.addData("Intake power", "%.2f", intake.getPower());
        telemetry.update();
    }

    @Override
    public void stop() {
        if (intake != null) {
            intake.setPower(0.0);
        }
    }
}
