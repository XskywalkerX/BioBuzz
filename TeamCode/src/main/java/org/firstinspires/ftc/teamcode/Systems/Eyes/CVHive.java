package org.firstinspires.ftc.teamcode.Systems.Eyes;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Util.Globals;

public class CVHive extends LinearOpMode {
    Limelight3A Limelight;
    @Override
    public void runOpMode() throws InterruptedException {
        Limelight = hardwareMap.get(Limelight3A.class, "limelight");
        while (opModeIsActive()) {
            Limelight.pipelineSwitch(1);
            Limelight.setPollRateHz(100);
            Limelight.start();
            while (opModeIsActive()) {
                LLResult result = Limelight.getLatestResult();
                if (result != null && result.isValid()) {
                    double tx = result.getTx();
                    double ty = result.getTy();
                    double ta = result.getTa();

                    telemetry.addData("TX", tx);
                    telemetry.addData("TY", ty);
                    telemetry.addData("TA", ta);

                    if (result.getTy() == 1){
                        telemetry.addData("Hive Stand", Globals.STAND_HIVE);
                        telemetry.update();
                    }else if (result.getTy() == 0){
                        telemetry.addData("Hive Tilted", Globals.TILTED_HIVE);
                        telemetry.update();
                    }


                    telemetry.addData("TY",result.getTy());
                    telemetry.addData("Hive Status", result);
                    telemetry.update();
                }
            }
        }
    }
}


