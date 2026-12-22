package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;

@Autonomous
public class AltGoalAuto extends OpMode {
    ArcadeDrive drive = new ArcadeDrive();
    ElapsedTime time = new ElapsedTime();
    boolean startCounting = true;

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

        if (time.seconds() >= 3 && time.seconds() < 5) {
            drive.drive(-.27, 0);
        } else if (time.seconds() >= 5 && time.seconds() < 7) {
           drive.drive(0, -0.12);
           drive.launch(.52);
        } else if (time.seconds() >= 7 && time.seconds() < 15){
            drive.stop();
            drive.intake(-1);
            drive.feedBall(1);
        } else {
            drive.stopFeedBall();
            drive.stopIntake();
            drive.stopLaunch();
        }
    }
}
