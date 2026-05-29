package org.firstinspires.ftc.teamcode.ProgramacaoRobo.Main;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos.TesteMotor;

@TeleOp
public class TesteMotorMain extends OpMode {

    TesteMotor motores = new TesteMotor();

    @Override
    public void init() {
        motores.init(hardwareMap);
    }

    @Override
    public void loop() {
        double botao = -gamepad1.left_stick_y;
        motores.setVelocidade(botao);
        telemetry.addData("Power", botao);


    }
}
