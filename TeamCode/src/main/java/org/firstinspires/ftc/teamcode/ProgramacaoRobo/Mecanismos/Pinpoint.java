package org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Pinpoint {
    private GoBildaPinpointDriver odo;

    private static final double XOFFSET_MM = 90;
    private static final double YOFFSET_MM = 80;

    public void init(HardwareMap hwMap){
        odo = hwMap.get(GoBildaPinpointDriver.class, "odo");
        odo.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.REVERSED);
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        odo.setOffsets(XOFFSET_MM, YOFFSET_MM, DistanceUnit.MM);

    }
    public void start() {
        odo.resetPosAndIMU();
    }

    public double getX(){
        return odo.getPosX(DistanceUnit.CM);


    }

    public double getRawX() {
        return odo.getEncoderX(); // Vê se os pulsos estão chegando
    }

    public double getY(){
        return odo.getPosY(DistanceUnit.CM);


    }
    public double getHeading(){
        return -odo.getHeading(AngleUnit.DEGREES);
    }


    public void Telemetry(Telemetry telemetry){
        telemetry.addData("X (CM)" , getX());
        telemetry.addData("Y (CM)" , getY());
        telemetry.addData("Heading" , getHeading());

    }

    public String getStatus() {
        return odo.getDeviceStatus().toString();
    }
    public void update(Telemetry telemetry){
        telemetry.update();
    }


    public void updatePinpoint(){
        odo.update();
    }


}
