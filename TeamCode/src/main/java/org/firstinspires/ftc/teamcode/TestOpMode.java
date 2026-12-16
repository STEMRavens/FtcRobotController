package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.Velocity;
import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;

//This code tells the car how to interpret gamepad input

@TeleOp
public class TestOpMode extends com.qualcomm.robotcore.eventloop.opmode.OpMode {
    ArcadeDrive drive = new ArcadeDrive();
    double forward, rotate;
    double[] powerLevels = {.5, .6};
    int powerLevel = 0;
    boolean pusherIsDown = false;
    double direction = 1;

    ElapsedTime time = new ElapsedTime();
    boolean startCounting = true;
    boolean endGameStart = false;



    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        while (startCounting) {
            time.reset();
            startCounting = false;
        }

        if (time.seconds() <= 120) {
            telemetry.addData("Time Left: ", 120 - (int) time.seconds() + " seconds");
        } else {
            telemetry.addData("Time Left: ", "0 seconds");
        }
        telemetry.addData("Target Power: ", powerLevels[powerLevel]);
        forward = -gamepad1.left_stick_y;
        rotate = gamepad1.right_stick_x;

        drive.drive(forward, rotate);

      if ((int) time.seconds() == 90 && !endGameStart){
          gamepad1.rumbleBlips(3);
          endGameStart = true;
      }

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
            powerLevel += 1;
        }
        if (gamepad1.dpadDownWasPressed()){
            powerLevel -= 1;
        }

        if (gamepad1.left_trigger_pressed) {
            drive.intake(-1 * direction);
        } else {
            drive.stopIntake();
        }

        /*
        if (gamepad1.right_bumper) {
            drive.feedBall(1 * direction);
        } else if (velocity >= 1100 && velocity <= 1300 && direction == 1) {
            drive.feedBall(1);
        } else {
            drive.stopFeedBall();
        }
         */

        // needs work
        if (gamepad1.right_bumper) {
            drive.feedBall(1 * direction);
        } else {
            switch (powerLevel) {
                case 0:
                    gamepad1.setLedColor(0,0,255, 1);
                    if (velocity >= 1100 && velocity <= 1300 && direction == 1) {
                        drive.feedBall(1);
                    }
                    break;
                case 1:
                    if (velocity >= 1300 && velocity <= 1500 && direction == 1) {
                        drive.feedBall(1);
                    }
                    break;
                default:
                    drive.stopFeedBall();
            }
        }

        if (gamepad1.right_trigger_pressed) {
            drive.launch(powerLevels[powerLevel] * direction);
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

