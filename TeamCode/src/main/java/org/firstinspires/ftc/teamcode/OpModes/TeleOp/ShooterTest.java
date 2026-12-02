package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Configurable
@TeleOp (name = "ST")
public class ShooterTest extends OpMode {

    DcMotorEx shooterPollen;
    DcMotorEx shooterNectar;
    DcMotorEx intake;

    public static double shooterPower = 1;


    @Override
    public void init() {
        shooterNectar = hardwareMap.get(DcMotorEx.class, "shooterNectar");
        shooterPollen = hardwareMap.get(DcMotorEx.class, "shooterPollen");
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        shooterPollen.setDirection(DcMotorSimple.Direction.REVERSE);
        shooterNectar.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    @Override
    public void loop() {

        telemetry.addData("Vel Pollen", shooterPollen.getVelocity());
        telemetry.addData("Vel Nectar", shooterNectar.getVelocity());
        telemetry.update();
        if (gamepad1.cross){
            shooterPollen.setPower(shooterPower);
        }else {
            shooterPollen.setPower(0);
        }
        if (gamepad1.circle){
            shooterNectar.setPower(shooterPower);
        }else {
            shooterNectar.setPower(0);
        }
        if  (gamepad1.square){
            intake.setPower(shooterPower);
        }else {
            intake.setPower(0);
        }
    }
}
