package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;

@TeleOp
public class OpMode extends com.qualcomm.robotcore.eventloop.opmode.OpMode {
    ArcadeDrive drive = new ArcadeDrive();
    double forward, rotate;
    //Defines the different power levels
    double[] powerLevels = {.5, .55};
    //Default index for power levels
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

        // Sets the local timer to 0 when loop starts
        while (startCounting) {
            time.reset();
            startCounting = false;
        }

        // Displays remaining time in the match
        if (time.seconds() <= 120) {
            telemetry.addData("Time Left: ", 120 - (int) time.seconds() + " seconds");
        } else {
            telemetry.addData("Time Left: ", "0 seconds");
        }

        // Displays current power level of the launch wheel
        telemetry.addData("Target Power: ", powerLevels[powerLevel]);

        // Sets left stick as forward/backward and right stick as rotation
        forward = -gamepad1.left_stick_y;
        rotate = gamepad1.right_stick_x;

        // Drives the robot
        drive.drive(forward, rotate);


        // Rumbles the controller when there is 30 seconds left in the match
        if ((int) time.seconds() == 90 && !endGameStart){
          gamepad1.rumbleBlips(3);
          endGameStart = true;
        }

        // Rumbles the controller and reverses direction of intake and launch wheel when y is pressed
        if (gamepad1.yWasPressed()) {
            gamepad1.rumbleBlips(1);
            if (direction == 1) {
                direction = -1;
            } else {
                direction = 1;
            }
        }

        // Displays current velocity of the launch wheel
        double velocity = drive.getVelocity();
        telemetry.addData("Current Velocity: ", velocity);

        // Increases/Decreases power level when dpad is pressed
        if (gamepad1.dpadUpWasPressed()){
            gamepad1.rumbleBlips(1);
            powerLevel += 1;
        }
        if (gamepad1.dpadDownWasPressed()){
            gamepad1.rumbleBlips(1);
            powerLevel -= 1;
        }

        // Spins the intake while left trigger is held
        if (gamepad1.left_trigger_pressed) {
            drive.intake(-1 * direction);
        } else {
            drive.stopIntake();
        }

        /*
        Feeds the ball to the launch wheel while right bumper is pressed or if the launch wheel is
        in a set velocity range

        Changes velocity range and color of controller LED depending on power level

        Vibrates controller if attempting to go over or under valid power level
         */
        if (gamepad1.right_bumper) {
            drive.feedBall(direction);
        } else {
            switch (powerLevel) {
                case 0:
                    gamepad1.setLedColor(0,255, 0, -1);
                    if (velocity >= 1100 && velocity <= 1300 && direction == 1) {
                        drive.feedBall(direction);
                    } else {
                        drive.stopFeedBall();
                    }
                    break;
                case 1:
                    gamepad1.setLedColor(255,0, 0, -1);
                    if (velocity >= 1300 && velocity <= 1400 && direction == 1) {
                        drive.feedBall(direction);
                    } else {
                        drive.stopFeedBall();
                    }
                    break;
                default:
                    gamepad1.rumbleBlips(2);
                    if (powerLevel > 1) {
                        powerLevel = 1;
                    } else if (powerLevel < 0) {
                        powerLevel = 0;
                    }
                    break;
            }
        }

        // Spins the launch wheel while right trigger is held
        if (gamepad1.right_trigger_pressed) {
            drive.launch(powerLevels[powerLevel] * direction);
        } else {
            drive.stopLaunch();
        }

        // Lowers or raises the pollen pusher when left bumper is pressed
        if (gamepad1.leftBumperWasPressed()) {
            if (pusherIsDown) {
                drive.lowerPollenPusher();
                pusherIsDown = false;
            } else {
                drive.raisePollenPusher();
                pusherIsDown = true;
            }
        }
    }
}

