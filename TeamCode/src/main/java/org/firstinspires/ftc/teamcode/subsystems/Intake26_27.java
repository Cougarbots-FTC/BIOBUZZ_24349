package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake26_27 {
    private DcMotor intake;
    private Gamepad driver1, driver2;
    public Intake26_27(OpMode mode) {
        driver1 = mode.gamepad1;
        driver2 = mode.gamepad2;

        HardwareMap hardwareMap = mode.hardwareMap;
        intake = hardwareMap.get(DcMotor.class, "Intake");   //e 1

    }

    public void teleOp() {


        if (driver2.right_trigger_pressed) {
            intake.setPower(-1);
        }
        else if (driver2.left_trigger_pressed) {
            intake.setPower(1);
        } else {
            intake.setPower(0);
        }


    }
}
