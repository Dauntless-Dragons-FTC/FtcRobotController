package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "BioBuzz Simple Autonomous", group = "StarterBot")
public class StarterBotAuto extends LinearOpMode {

    // Tune these on the field
    private static final double STRAFE_POWER = 0.5;
    private static final long STRAFE_TIME_MS = 300;
    private static final double FORWARD_POWER = 0.4;
    private static final long FORWARD_TIME_MS = 200;

    private DcMotor leftFrontDrive;
    private DcMotor rightFrontDrive;
    private DcMotor leftBackDrive;
    private DcMotor rightBackDrive;

    @Override
    public void runOpMode() {

        // Initialize drive motors
        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "right_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class, "left_back_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");

        // Set motor directions
        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);

        // Set drivetrain braking
        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        // STEP 1: Strafe left a little
        // Order: left front, right front, left back, right back
        move(-STRAFE_POWER, STRAFE_POWER, STRAFE_POWER, -STRAFE_POWER, STRAFE_TIME_MS);

        // STEP 2: Drive forward
        move(FORWARD_POWER, FORWARD_POWER, FORWARD_POWER, FORWARD_POWER, FORWARD_TIME_MS);

        telemetry.addData("Status", "Done");
        telemetry.update();
    }

    // Run the motors for a set time, stop, then pause so the robot settles
    private void move(double leftFront, double rightFront,
                      double leftBack, double rightBack, long timeMs) {
        if (!opModeIsActive()) {
            return;
        }

        setDrivePower(leftFront, rightFront, leftBack, rightBack);
        sleep(timeMs);
        setDrivePower(0, 0, 0, 0);
        sleep(345);
    }

    private void setDrivePower(double leftFront, double rightFront,
                               double leftBack, double rightBack) {
        leftFrontDrive.setPower(leftFront);
        rightFrontDrive.setPower(rightFront);
        leftBackDrive.setPower(leftBack);
        rightBackDrive.setPower(rightBack);
    }
}