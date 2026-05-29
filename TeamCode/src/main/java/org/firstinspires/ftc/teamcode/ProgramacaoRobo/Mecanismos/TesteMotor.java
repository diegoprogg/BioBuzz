package org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TesteMotor {
    DcMotor motor, motor2;

    public void init(HardwareMap hwMap){
        motor =  hwMap.get(DcMotor.class, "motor");
        motor2 =  hwMap.get(DcMotor.class, "motor2");
        motor2.setDirection(DcMotor.Direction.REVERSE);
    }

    public void setVelocidade(double velocidade){
        motor.setPower(velocidade);
        motor2.setPower(velocidade);
    }

    public void pararMotor(){
        motor.setPower(0);
        motor2.setPower(0);
    }
}
