package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ServoDauntless extends OpMode {

    Servo servo1;

    @Override
    public void init() {
        servo1 = hardwareMap.servo.get("servo_pos");
    }

    @Override
    public void loop() {

        if (gamepad1.cross){
            servo1.setPosition(0);
        } else if (gamepad1.triangle){
            servo1.setPosition(1);
        } else if (gamepad1.square){
            servo1.setPosition(0.5);
        } else {
            servo1.setPosition(0.25);
        }

        telemetry.addData("Servo Position", servo1.getPosition());
        telemetry.update();

    }
}
