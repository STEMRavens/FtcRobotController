package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.Velocity;
import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;

//This code tells the car how to interpret gamepad input

@TeleOp
public class TestOpMode extends com.qualcomm.robotcore.eventloop.opmode.OpMode {
    ArcadeDrive drive = new ArcadeDrive();
    double forward, rotate;
    double power = .45;
    boolean pusherIsDown = false;
    double direction = 1;


    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        telemetry.addData("Target Power: ", power);
        forward = -gamepad1.left_stick_y;
        rotate = gamepad1.right_stick_x;

        drive.drive(forward, rotate);

        if (gamepad1.bWasPressed()) {
            if (direction == 1) {
                direction = -1;
            } else {
                direction = 1;
            }
        }

        double velocity = drive.getVelocity();
        telemetry.addData("Current Velocity: ", velocity);

        if (gamepad1.dpadUpWasPressed()){
            power += .05;
        }
        if (gamepad1.dpadDownWasPressed()){
            power -= .05;
        }

        if (gamepad1.left_trigger_pressed) {
            drive.intake(-1 * direction);
        } else {
            drive.stopIntake();
        }

        if (gamepad1.right_bumper) {
            drive.feedBall(1 * direction);
        } else {
            drive.stopFeedBall();
        }

        if (gamepad1.right_trigger_pressed) {
            drive.launch(power * direction);
        } else {
            drive.stopLaunch();
        }

        if (gamepad1.leftBumperWasPressed()) {
            if (pusherIsDown) {
                drive.lowerPollenPusher();
                pusherIsDown = false;
            } else{
                drive.raisePollenPusher();
                pusherIsDown = true;
            }
        }
    }
}

