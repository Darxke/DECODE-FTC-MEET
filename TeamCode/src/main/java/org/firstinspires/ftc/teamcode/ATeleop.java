package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name = "ATeleop")
public class ATeleop extends LinearOpMode {
    private DcMotor leftBack;
    private DcMotor leftFront;
    private DcMotor rightBack;
    private DcMotor rightFront;
    private DcMotor intake;
    private DcMotor outtake;

    private CRServo intakeM; // CRServo, not Servo
    private Servo outtakeL;
    private CRServo outtakeR;

    @Override
    public void runOpMode()  {

        leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        leftBack = hardwareMap.get(DcMotor.class, "leftBack");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        rightBack = hardwareMap.get(DcMotor.class, "rightBack");
        intake = hardwareMap.get(DcMotor.class, "intake");
        outtake = hardwareMap.get(DcMotor.class, "outtake");
        intakeM = hardwareMap.get(CRServo.class, "intakeM");
        outtakeL = hardwareMap.get(Servo.class, "outtakeL"); // CRServo mapping

        // CRServo mapping

        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.REVERSE);
        outtake.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();
        if (opModeIsActive()){
            while (opModeIsActive()){
                float LFspeed = gamepad1.left_stick_y - gamepad1.left_stick_x - gamepad1.right_stick_x;
                float LBspeed = gamepad1.left_stick_y + gamepad1.left_stick_x - gamepad1.right_stick_x;

                float RFspeed = gamepad1.left_stick_y + gamepad1.left_stick_x + gamepad1.right_stick_x;
                float RBspeed = gamepad1.left_stick_y - gamepad1.left_stick_x + gamepad1.right_stick_x;
                double maxSpeed = 1;
                if (gamepad1.left_bumper) {
                    maxSpeed = 0.4;
                } else if (gamepad1.right_bumper) {
                    maxSpeed = 0.3;
                }
                LFspeed = (float) Range.clip(LFspeed, -maxSpeed, maxSpeed);
                LBspeed = (float) Range.clip(LBspeed, -maxSpeed, maxSpeed);
                RFspeed = (float) Range.clip(RFspeed, -maxSpeed, maxSpeed);
                RBspeed = (float) Range.clip(RBspeed, -maxSpeed, maxSpeed);
                leftFront.setPower(LFspeed);
                leftBack.setPower(LBspeed);
                rightFront.setPower(RFspeed);
                rightBack.setPower(RBspeed);

                // ================== TOGGLES ==================
                // Right bumper: toggle both intakes + CRServo
                if (gamepad2.right_bumper) {
                    if ( intake.getPower() == 0) {
                        intake.setPower(1.0);
                        intakeM.setPower(1.0);// CRServo forward
                    } else {
                        intake.setPower(0);
                        intakeM.setPower(0); // CRServo stop
                    }
                    while (opModeIsActive() && gamepad2.right_bumper) { idle(); }
                }

                // B button: toggle outtake
                // inside loop
                if (gamepad2.y) {
                    // open servo
                    outtakeL.setPosition(0.267);
                }
                else if (gamepad2.a){
                    // default servo position
                    outtakeL.setPosition(0);
                }

                if (gamepad2.b) {

                    intakeM.setPower(1.0);
                    outtake.setPower(1.0);
                }
                if (gamepad2.x){
                    outtake.setPower(0.0);
                    intakeM.setPower(0);
                }


// DO NOT block with while(...gamepad2.b). Let the loop iterate.

                // ==============================================
            }
        }
    }
}
