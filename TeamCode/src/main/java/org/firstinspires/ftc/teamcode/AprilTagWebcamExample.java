package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.AprilTagWebcam;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

@Autonomous
public class AprilTagWebcamExample extends OpMode {
    AprilTagWebcam aprilTagWebcam = new AprilTagWebcam();

    @Override
    public void init() {
        aprilTagWebcam.init(hardwareMap, telemetry);
    }

    // Runs after INIT, before START: this is when Camera Stream works
    @Override
    public void init_loop() {
        loop();
    }

    @Override
    public void loop() {
        // update the vision portal
        aprilTagWebcam.update();

        // show everything the camera sees: season clusters and your practice tag
        for (AprilTagDetection detection : aprilTagWebcam.getDetectedTags()) {
            aprilTagWebcam.displayDetectionTelemetry(detection);
        }
    }

    @Override
    public void stop() {
        aprilTagWebcam.stop();
    }
}