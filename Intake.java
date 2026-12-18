package org.firstinspires.ftc.teamcode.BioBuzz.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.BioBuzz.Constants.RobotConstants;

/** Gère le moteur d’intake et les deux servos d’admission. */
public class Intake {
    private final DcMotor intakeMotor;
    private final CRServo leftServo;
    private final CRServo rightServo;

    public Intake(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, RobotConstants.INTAKE_MOTOR_NAME);
        leftServo = hardwareMap.get(CRServo.class, RobotConstants.LEFT_INTAKE_SERVO_NAME);
        rightServo = hardwareMap.get(CRServo.class, RobotConstants.RIGHT_INTAKE_SERVO_NAME);

        intakeMotor.setZeroPowerBehavior(RobotConstants.INTAKE_ZERO_POWER_BEHAVIOR);
        leftServo.setPower(RobotConstants.ZERO_POWER);
        rightServo.setPower(RobotConstants.ZERO_POWER);
        rightServo.setDirection(RobotConstants.RIGHT_INTAKE_SERVO_DIRECTION);
    }

    public void setPower(double power) {
        intakeMotor.setPower(power);
        leftServo.setPower(power);
        rightServo.setPower(power);
    }

    public void stop() {
        setPower(RobotConstants.ZERO_POWER);
    }
}
