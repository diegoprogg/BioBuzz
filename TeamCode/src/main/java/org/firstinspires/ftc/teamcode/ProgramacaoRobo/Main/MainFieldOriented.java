package org.firstinspires.ftc.teamcode.ProgramacaoRobo.Main;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos.Intake;
import org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos.MecanumDrive;
import org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos.MecanumDriveFieldOriented;
import org.firstinspires.ftc.teamcode.ProgramacaoRobo.Mecanismos.Pinpoint;


@TeleOp (name = "Mecanum Drive FieldOriented" , group = "Drive")
public class MainFieldOriented extends OpMode {

    Pinpoint pinpoint = new Pinpoint();

    Intake intake = new Intake();

    MecanumDriveFieldOriented driveFieldOriented = new MecanumDriveFieldOriented();

    @Override
    public void init()
    {
        //Inicializar classes
        driveFieldOriented.init(hardwareMap);
        pinpoint.init(hardwareMap);
        intake.init(hardwareMap);
    }


    @Override
    public void start() {
        //Start do pinpoint
        pinpoint.start();
    }

    @Override
    public void loop() {
        pinpoint.updatePinpoint();
        //Sets de direção
        double forward = -gamepad1.left_stick_y;
        double turn = gamepad1.left_stick_x;
        double rotate = -gamepad1.right_stick_x;


        boolean switchModeToFloat = gamepad1.right_bumper;
        boolean switchModeToBrake = gamepad1.left_bumper;

        boolean onOffIntake = gamepad1.a;



        //Drive
        driveFieldOriented.driveFieldRelative(forward, turn, rotate);


        //Pinpoint


        // 2. Agora você lê os dados
        double x = pinpoint.getX();
        double y = pinpoint.getY();
        double h = pinpoint.getHeading();

        // 3. Adiciona na fila da telemetria
        pinpoint.Telemetry(telemetry);

//        telemetry.addData("X Raw", pinpoint.getRawX());
//        telemetry.addData("X (cm)", x);
//        telemetry.addData("Y (cm)", y);
//        telemetry.addData("Heading", h);
//        telemetry.addData("Status", pinpoint.getStatus());

        // 4. Manda tudo pro Driver Station de uma vez só no final
        telemetry.update();


        if (switchModeToFloat){
            driveFieldOriented.switchToFloatInR1();
        }

        if (switchModeToBrake){
            driveFieldOriented.switchToBrakeInL1();
        }

        if (onOffIntake){
            intake.ligarIntake();
        }

        if(!onOffIntake){
            intake.desligarIntake();
        }

    }
}
