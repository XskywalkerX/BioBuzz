package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DigitalChannel;

@TeleOp(name = "Beam Breaker Test", group = "test")
public class BeamBreakerTest extends OpMode {
    private DigitalChannel beamBreaker;
    private boolean previousBeamBroken;
    private int ballsDetected;

    @Override
    public void init() {
        beamBreaker = hardwareMap.get(DigitalChannel.class, "BeamBreaker");
        beamBreaker.setMode(DigitalChannel.Mode.INPUT);
        // Break-beam sensors commonly read LOW while blocked.
        previousBeamBroken = !beamBreaker.getState();
        telemetry.addLine("Beam breaker ready");
        telemetry.addLine("Move a ball through the sensor to test it.");
        telemetry.update();
    }

    @Override
    public void loop() {
        boolean beamBroken = !beamBreaker.getState();
        // A pass is complete when the beam changes from blocked back to clear.
        // This counts once per ball instead of counting every loop it blocks.
        boolean ballPassed = !beamBroken && previousBeamBroken;
        if (ballPassed) {
            ballsDetected++;
        }
        previousBeamBroken = beamBroken;
        telemetry.addData("Beam", beamBroken ? "BLOCKED" : "CLEAR");
        telemetry.addData("Ball passes", ballsDetected);
        telemetry.addData("Status", ballPassed ? "Ball passed!" : (beamBroken ? "Ball in beam" : "Waiting for ball"));
        telemetry.update();
    }
}
