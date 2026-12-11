package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Outtake26_27 {
    private DcMotorEx outtake, outtake2;
    private Gamepad driver1, driver2;

    //TODO: Tune this lovely guy. Should it be higher or lower??? We may never know until the day of comp
    private int outtakeVelocity = 1500;
    public Outtake26_27(OpMode mode) {
        driver1 = mode.gamepad1;
        driver2 = mode.gamepad2;

        HardwareMap hardwareMap = mode.hardwareMap;
        outtake = hardwareMap.get(DcMotorEx.class, "Outtake");   //e 3

    }
    public void teleOp() {
        //outtake.setPower(-driver2.left_stick_y);

        if (driver2.aWasPressed()) {
            outtake.setVelocity(-outtakeVelocity);
        } else if (driver2.bWasPressed()){
            outtake.setVelocity(0);
        }

        // More power Rabbit!
        if (driver2.xWasPressed()) {
            outtakeVelocity -= 10; //actually increases the velocity
        }
        else if (driver2.yWasPressed()) {
            outtakeVelocity += 10; //decrease the power
        }
    }

    public void addTelemetry(OpMode opMode) {
        opMode.telemetry.addData("Left Stick Y Power: ", outtake.getVelocity());
        opMode.telemetry.update();
    }
}
