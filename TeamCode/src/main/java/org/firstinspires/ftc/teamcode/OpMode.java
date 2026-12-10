package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;

//This code tells the car how to interpret gamepad input

@TeleOp
public class OpMode extends com.qualcomm.robotcore.eventloop.opmode.OpMode {
    ArcadeDrive drive = new ArcadeDrive();
    double forward, rotate;
    boolean pusherIsDown = false;

    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        rotate = gamepad1.right_stick_x;

        drive.drive(forward, rotate);

        if (gamepad1.left_trigger_pressed) {
            drive.intake(-1);
        } else {
            drive.stopIntake();
        }

        if (gamepad1.right_bumper) {
            drive.feedBall(1);
        } else {
            drive.stopFeedBall();
        }

        if (gamepad1.right_trigger_pressed) {
            drive.launch(.45);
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

