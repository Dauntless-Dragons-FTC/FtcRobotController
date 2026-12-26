package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.List;

/**
 * Shows how far away AprilTags are, using a Logitech webcam. Needs FTC SDK 12.0 or newer.
 * The robot does not move.
 */
@TeleOp(name = "AprilTag Distance", group = "Vision")
public class AprilTagDistance extends LinearOpMode {

    // To test with your own printed tag, set its ID and the width of its black square.
    // Leave the ID at -1 to use only the season's field tags.
    private static final int PRACTICE_TAG_ID = -1;
    private static final double PRACTICE_TAG_SIZE_INCHES = 4.0;

    @Override
    public void runOpMode() {
        AprilTagLibrary season = AprilTagGameDatabase.getCurrentGameTagLibrary();
        AprilTagLibrary.Builder library = new AprilTagLibrary.Builder().addLibrary(season);

        if (PRACTICE_TAG_ID >= 0
                && season.lookupTag(PRACTICE_TAG_ID) == null
                && season.lookupCluster(PRACTICE_TAG_ID) == null) {
            library.addTag(PRACTICE_TAG_ID, "Practice", PRACTICE_TAG_SIZE_INCHES, DistanceUnit.INCH);
        }

        AprilTagProcessor aprilTag = new AprilTagProcessor.Builder()
                .setTagLibrary(library.build())
                .build();

        // "Webcam 1" must match the name in your robot configuration
        VisionPortal portal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(aprilTag)
                .build();

        telemetry.addLine("Ready. Press START.");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            List<AprilTagDetection> detections = aprilTag.getDetections();
            telemetry.addData("Targets seen", detections.size());

            for (AprilTagDetection detection : detections) {
                if (detection instanceof AprilTagClusterDetection) {
                    AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
                    telemetry.addLine("\n" + cluster.metadata.name);
                    showPose(cluster);
                } else if (detection instanceof AprilTagSingleDetection) {
                    AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
                    telemetry.addLine("\nTag ID " + single.id);
                    showPose(single);
                }
            }

            telemetry.update();
            sleep(50);
        }

        portal.close();
    }

    private void showPose(AprilTagDetection detection) {
        if (detection.ftcPose == null) {
            telemetry.addLine("Seen, but size unknown (see PRACTICE_TAG_ID)");
            return;
        }
        telemetry.addData("Distance", "%.1f in", detection.ftcPose.range);
        telemetry.addData("Bearing", "%.1f deg (+ is left)", detection.ftcPose.bearing);
        telemetry.addData("Yaw", "%.1f deg", detection.ftcPose.yaw);
        telemetry.addData("Right / Forward / Up", "%.1f / %.1f / %.1f in",
                detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z);
    }
}