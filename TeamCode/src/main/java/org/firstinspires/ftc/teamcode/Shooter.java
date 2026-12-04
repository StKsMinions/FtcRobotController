package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    private final DcMotorSimple ShooterMotor;

    public Shooter (HardwareMap hwMap) {
        // Declare our motors
        // Make sure your ID's match your configuration
        ShooterMotor = hwMap.get(DcMotorSimple.class, "Shooter");
    }
    public void Spinup(){

        ShooterMotor.setPower(1);
    }
    public void Spindown(){

        ShooterMotor.setPower(0);
    }
}