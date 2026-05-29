package org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//UNUSED, We're using Pinpoint
public class Odometry {

    private DcMotorEx left, right, front;
    private IMU imu;

    public double x = 0;
    public double y = 0;
    public double heading = 0;

    private double lastLeft, lastRight, lastFront;

    public Odometry(HardwareMap hw) {

        // Encoders (dead wheels)
        left = hw.get(DcMotorEx.class, "leftOdo");
        right = hw.get(DcMotorEx.class, "rightOdo");
        front = hw.get(DcMotorEx.class, "frontOdo");

        left.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        right.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        front.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        left.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        right.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        front.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        // IMU novo
        imu = hw.get(IMU.class, "imu");

        IMU.Parameters parameters = new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.UP,
                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
                )
        );

        imu.initialize(parameters);
    }
    public void update() {

        double leftPos = left.getCurrentPosition();
        double rightPos = right.getCurrentPosition();
        double frontPos = front.getCurrentPosition();

        double dL = leftPos - lastLeft;
        double dR = rightPos - lastRight;
        double dF = frontPos - lastFront;

        lastLeft = leftPos;
        lastRight = rightPos;
        lastFront = frontPos;

        heading = imu.getRobotYawPitchRollAngles()
                .getYaw(AngleUnit.DEGREES);


        double dY_local = (dL + dR) / 2.0;
        double dX_local = dF;


        double cos = Math.cos(heading);
        double sin = Math.sin(heading);

        double dX_field = dX_local * cos - dY_local * sin;
        double dY_field = dX_local * sin + dY_local * cos;

        x += dX_field;
        y += dY_field;
    }
}