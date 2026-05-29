package org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Intake {

    DcMotor motorIntake;


    public void init(HardwareMap hw){
        motorIntake = hw.get(DcMotor.class, "motor_intake");
        motorIntake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        motorIntake.setDirection(DcMotorSimple.Direction.FORWARD);
    }


    public void ligarIntake(){
        motorIntake.setPower(1);
    }
    public void desligarIntake(){motorIntake.setPower(0);}

}
