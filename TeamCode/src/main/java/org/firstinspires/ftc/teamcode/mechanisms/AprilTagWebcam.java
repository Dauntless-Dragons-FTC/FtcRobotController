// Based on the code shown in Brogan M. Pratt's AprilTag webcam video, updated for FTC SDK 12.0.
package org.firstinspires.ftc.teamcode.mechanisms;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;
import java.util.List;

public class AprilTagWebcam {
    // Your own printed tags. Set the size to the width of the black square.
    private static final int[] PRACTICE_TAG_IDS = {20, 21};
    private static final double PRACTICE_TAG_SIZE_INCHES = 6.5;

    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private List<AprilTagDetection> detectedTags = new ArrayList<>();
    private Telemetry telemetry;

    public void init(HardwareMap hwMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        AprilTagLibrary season = AprilTagGameDatabase.getCurrentGameTagLibrary();
        AprilTagLibrary.Builder library = new AprilTagLibrary.Builder().addLibrary(season);
        for (int id : PRACTICE_TAG_IDS) {
            if (season.lookupTag(id) == null && season.lookupCluster(id) == null) {
                library.addTag(id, "Practice", PRACTICE_TAG_SIZE_INCHES, DistanceUnit.INCH);
            }
        }

        aprilTagProcessor = new AprilTagProcessor.Builder()
                .setTagLibrary(library.build())
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
                .build();

        VisionPortal.Builder builder = new VisionPortal.Builder();
        builder.setCamera(hwMap.get(WebcamName.class, "Webcam 1"));
        builder.setCameraResolution(new Size(640, 480));
        builder.addProcessor(aprilTagProcessor);

        visionPortal = builder.build();
    }

    public void update() {
        detectedTags = aprilTagProcessor.getDetections();
    }

    public List<AprilTagDetection> getDetectedTags() {
        return detectedTags;
    }

    public void displayDetectionTelemetry(AprilTagDetection detection) {
        if (detection == null) {
            return;
        }

        if (detection instanceof AprilTagClusterDetection) {
            AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
            telemetry.addLine("\n==== " + cluster.metadata.name);
        } else if (detection instanceof AprilTagSingleDetection) {
            AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
            if (single.metadata == null) {
                telemetry.addLine(String.format("\n==== (ID %d) Unknown", single.id));
                telemetry.addLine(String.format("Center %6.0f %6.0f   (pixels)",
                        single.center.x, single.center.y));
                return;
            }
            telemetry.addLine(String.format("\n==== (ID %d) %s", single.id, single.metadata.name));
        }

        if (detection.ftcPose == null) {
            return;
        }
        telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (cm)",
                detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
        telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)",
                detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
        telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (cm, deg, deg)",
                detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
    }

    /** Single tags only. Returns null if that ID isn't visible. */
    public AprilTagSingleDetection getTagBySpecificId(int id) {
        for (AprilTagDetection detection : detectedTags) {
            if (detection instanceof AprilTagSingleDetection
                    && ((AprilTagSingleDetection) detection).id == id) {
                return (AprilTagSingleDetection) detection;
            }
        }
        return null;
    }

    public void stop() {
        if (visionPortal != null) {
            visionPortal.close();
        }
    }
}