package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Simple Motor", group = "Practice")
public class SimpleMotor extends LinearOpMode {

    @Override
    public void runOpMode() {
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");

        waitForStart();

        while (opModeIsActive()) {
            // Up on the stick reads negative, so flip it
            double power = -gamepad1.left_stick_y;
            motor.setPower(power);

            telemetry.addData("Motor power", power);
            telemetry.update();
        }
    }
}