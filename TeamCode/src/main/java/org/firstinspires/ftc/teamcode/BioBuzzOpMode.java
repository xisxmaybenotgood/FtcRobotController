package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp
public class BioBuzzOpMode extends OpMode {
    MecanumDrive drive = new MecanumDrive();
    Intake intake = new Intake();


    double forward, strafe, rotate, intakeSpin;

    @Override
    public void init() {
        drive.init(hardwareMap);

    }
    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;
        intakeSpin = 1;

        // The drive command happens down in the if statements so,
        // remove this drive command:
        drive.drive(forward,strafe,rotate);

        telemetry.addLine("Press A to reset Yaw");
        telemetry.addLine("Hold left bumper to drive in robot relative");
        telemetry.addLine("The left joystick sets the robot direction");
        telemetry.addLine("Moving the right joystick left and right turns the robot");


        if (gamepad1.a && gamepad1.b){
            drive.getIMU().resetYaw();
        }
        if (gamepad1.left_bumper) {
            drive.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        } else {
            drive.driverFieldRelative(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }
        if (gamepad1.leftTriggerWasPressed()){
            intake.spin(1);
            telemetry.addLine("thisIsNotWorking");
        }
    }
}
