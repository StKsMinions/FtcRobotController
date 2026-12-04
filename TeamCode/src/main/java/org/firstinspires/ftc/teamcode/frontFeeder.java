package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class frontFeeder {
    private DcMotorSimple feederMotor;

    public frontFeeder(HardwareMap hwMap) {
        // Declare our motors
        // Make sure your ID's match your configuration
        feederMotor = hwMap.get(DcMotorSimple.class,"Feeder");
    }

    public void activateCollection(){
        feederMotor.setPower(1);
    }
    public void deactivateCollection(){
        feederMotor.setPower(0);
    }

}

