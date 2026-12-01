package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class shooterMotor {
}
private DcMotorSimple shooterMotor;

public shooterMotor (HardwareMap hwMap) {
    // Declare our motors
    // Make sure your ID's match your configuration
    shooterMotor = hwMap.get(DcMotorSimple.class, "test2");
}