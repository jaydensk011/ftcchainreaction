package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "BioBuzz Main", group = "Biobuzz")
public class BioBuzzMain extends OpMode {
    private DcMotor intake;

    @Override
    public void init() {
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setPower(0.0);

        telemetry.addData("Status", "Intake ready");
        telemetry.addData("Control", "Hold right trigger to intake; left trigger to reverse");
        telemetry.update();
    }

    @Override
    public void loop() {
        double forward = gamepad1.right_trigger;
        double reverse = gamepad1.left_trigger;
        double intakePower = forward - reverse;

        intake.setPower(intakePower);

        telemetry.addData("Intake power", "%.2f", intakePower);
        telemetry.addData("Control", intakePower > 0.0 ? "Intaking"
                : intakePower < 0.0 ? "Reversing"
                : "Stopped");
        telemetry.update();
    }

    @Override
    public void stop() {
        intake.setPower(0.0);
    }
}
