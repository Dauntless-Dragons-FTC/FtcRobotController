package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Simple Motor", group = "Practice")
public class SimpleMotor extends LinearOpMode {

    static final double MAX_POWER = 2000.0 / 6000.0;  // lower or raise to tune speed

    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();

        while (opModeIsActive()) {
            double power = -gamepad1.left_stick_y * MAX_POWER;
            motor.setPower(power);

            telemetry.addData("Motor power", power);
            telemetry.update();
        }
    }
}