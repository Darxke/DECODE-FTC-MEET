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
@Autonomous(name = "RR1.0: Spline-Line-Strafe Demo", group = "Autonomous")
public class AutoTest extends LinearOpMode {
    private DcMotorEx outtake;
    private CRServo intakeM;
    @Override
    public void runOpMode() {
        // Start pose — place robot here. Change if your field frame is different.
        outtake = hardwareMap.get(DcMotorEx.class, "outtake");
        intakeM = hardwareMap.get(CRServo.class, "intakeM");
        outtake.setDirection(DcMotorSimple.Direction.REVERSE);
        Pose2d start = new Pose2d(-15.0, -15.0, Math.toRadians(225));

        // Your RR 1.0 drive (ctor with start pose, like in your file)
        MecanumDrive drive = new MecanumDrive(hardwareMap, start);

        // === Path you requested ===
        Action forward = drive.actionBuilder(start)
                .strafeToConstantHeading(new Vector2d(-20,-20))
                .build();
        Action path = drive.actionBuilder(new Pose2d(-17, -17, Math.toRadians(225)))
                .splineTo(new Vector2d(-12.5, -38), Math.toRadians(270))
                .lineToY(-52)
                .strafeToLinearHeading(new Vector2d(-15, -15), Math.toRadians(225))
                .splineToLinearHeading(new Pose2d(12.5, -38, Math.toRadians(270)), Math.toRadians(270))
                .lineToY(-52)
                .strafeToLinearHeading(new Vector2d(-15, -15), Math.toRadians(225))
                .build();

        telemetry.addLine("Ready (RR 1.0). Set robot at start pose.");
        telemetry.update();

        waitForStart();
        if (isStopRequested()) return;

        // Run the whole thing
        outtake.setPower(1);
        intakeM.setPower(1);
        sleep(3000);
        Actions.runBlocking(forward);
        sleep(3000);
        outtake.setPower(0);
        intakeM.setPower(0);
        Actions.runBlocking(path);
    }
}
