package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.MecanumDrive; // RR 1.0 quickstart drive

@Config
@Autonomous(name = "RRAuto", group = "Autonomous")
public class AutoTest extends LinearOpMode {
    private DcMotorEx outtake;
    private CRServo intakeM;
    private DcMotorEx intake;
    private Servo outtakeL;
    @Override
    public void runOpMode() {
        // Start pose — place robot here. Change if your field frame is different.
        outtake = hardwareMap.get(DcMotorEx.class, "outtake");
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intakeM = hardwareMap.get(CRServo.class, "intakeM");
        outtakeL = hardwareMap.get(Servo.class, "outtakeL");
        outtake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        Pose2d start = new Pose2d(-52, -52, Math.toRadians(225));

        // Your RR 1.0 drive (ctor with start pose, like in your file)
        MecanumDrive drive = new MecanumDrive(hardwareMap, start);

        // === Path you requested ===

        Action back = drive.actionBuilder(start)
                .strafeToConstantHeading(new Vector2d(-34, -34))
                .build();
        Action forward = drive.actionBuilder(new Pose2d(-34,-34, Math.toRadians(225)))
                .strafeToConstantHeading(new Vector2d(-52,-52))
                .build();
        Action out = drive.actionBuilder(new Pose2d(-34, -34, Math.toRadians(225)))
                .strafeToConstantHeading(new Vector2d(-5, -30))
                .build();

        telemetry.addLine("Ready (RR 1.0). Set robot at start pose.");
        telemetry.update();

        waitForStart();
        if (isStopRequested()) return;

        // Run the whole thing
        outtake.setPower(0.8);
        sleep(2000);
        intakeM.setPower(1);
        intake.setPower(0.5);
        sleep(1000);
        Actions.runBlocking(back);
        sleep(1000);
        outtakeL.setPosition(0.267);
        sleep(300);
        outtakeL.setPosition(0);
        sleep(1000);
        outtakeL.setPosition(0.267);
        sleep(1000);
        outtakeL.setPosition(0);
//        intake.setPower(1);
        sleep(500);
        Actions.runBlocking(out);
//        Actions.runBlocking(forward);
//        sleep(1000);
//        Actions.runBlocking(back);
//        outtakeL.setPosition(0);
//        sleep(3000);
 //       Actions.runBlocking(path);
 //       Actions.runBlocking(score);
    }
}
