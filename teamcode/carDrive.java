package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class carDrive extends LinearOpMode {
    private DcMotorEx flMotor;
    private DcMotorEx frMotor;
    private DcMotorEx blMotor;
    private DcMotorEx brMotor;

    @Override
    public void runOpMode(){
        initialize();

        waitForStart();

        while (opModeIsActive()){
            flMotor.setPower(gamepad1.right_trigger + (gamepad1.left_stick_x / 2) - (gamepad1.left_trigger ));
            frMotor.setPower(gamepad1.right_trigger - (gamepad1.left_stick_x / 2)- (gamepad1.left_trigger));
            blMotor.setPower(gamepad1.right_trigger + (gamepad1.left_stick_x / 2) - (gamepad1.left_trigger));
            brMotor.setPower(gamepad1.right_trigger - (gamepad1.left_stick_x / 2) - (gamepad1.left_trigger));

        }

    }


    public void initialize(){
        flMotor = hardwareMap.get(DcMotorEx.class, "flMotor");
        frMotor = hardwareMap.get(DcMotorEx.class, "frMotor");
        blMotor = hardwareMap.get(DcMotorEx.class, "blMotor");
        brMotor = hardwareMap.get(DcMotorEx.class, "brMotor");

        flMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        frMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        blMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        brMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        flMotor.setDirection(DcMotorEx.Direction.REVERSE);
        blMotor.setDirection(DcMotorEx.Direction.REVERSE);
    }
}
