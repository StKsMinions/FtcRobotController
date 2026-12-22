package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous
public class Auto_mode extends LinearOpMode {

    driveTrain drive_train;

    @Override
    public void runOpMode() {
        drive_train = new driveTrain(hardwareMap);
        int targetVelocity;
        ElapsedTime autoTimer;

        targetVelocity = 1160;
        autoTimer = new ElapsedTime();
        waitForStart();
        if (opModeIsActive()) {

            // Robot drives forward 2000 milliseconds to no longer touch the wall
            autoTimer.reset();
            while (autoTimer.milliseconds() <= 2000 && opModeIsActive()) {
                drive_train.moverobot(.25, 0, 0 );
            }
            drive_train.moverobot(0, 0, 0);
        }


    }
}