package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Holder {
    private Servo holder;
    private Gamepad driver1, driver2;
    public Holder(OpMode mode) {
        driver1 = mode.gamepad1;
        driver2 = mode.gamepad2;

        HardwareMap hardwareMap = mode.hardwareMap;
        holder = hardwareMap.get(Servo.class, "Holder");
    }

    public void teleOp() {


        if (driver2.leftBumperWasPressed()) {
            holder.setPosition(1);
        }
        else if (driver2.rightBumperWasPressed()) {
            holder.setPosition(0);
        }

    }
}
