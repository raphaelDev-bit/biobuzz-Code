package org.firstinspires.ftc.teamcode.BioBuzz.Constants;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/** Réunit les réglages modifiables du robot au même endroit. */
public final class RobotConstants {
    private RobotConstants() {
        // Classe utilitaire : elle ne doit pas être instanciée.
    }

    // Nom affiché dans la liste des OpModes FTC.
    public static final String OPMODE_NAME = "BioBuzz StarterBot Teleop";
    public static final String OPMODE_GROUP = "StarterBot";

    // Noms des appareils tels qu’ils sont définis dans la configuration FTC.
    public static final String LEFT_DRIVE_NAME = "left_drive";
    public static final String RIGHT_DRIVE_NAME = "right_drive";
    public static final String INTAKE_MOTOR_NAME = "intake";
    public static final String LEFT_INTAKE_SERVO_NAME = "left_intake_servo";
    public static final String RIGHT_INTAKE_SERVO_NAME = "right_intake_servo";
    public static final String LAUNCHER_MOTOR_NAME = "launcher";
    public static final String WINDMILL_SERVO_NAME = "windmill";

    // Directions et comportements des moteurs/servos.
    public static final DcMotor.Direction LEFT_DRIVE_DIRECTION = DcMotor.Direction.FORWARD;
    public static final DcMotor.Direction RIGHT_DRIVE_DIRECTION = DcMotor.Direction.REVERSE;
    public static final DcMotor.ZeroPowerBehavior DRIVE_ZERO_POWER_BEHAVIOR =
            DcMotor.ZeroPowerBehavior.BRAKE;
    public static final DcMotor.ZeroPowerBehavior INTAKE_ZERO_POWER_BEHAVIOR =
            DcMotor.ZeroPowerBehavior.BRAKE;
    public static final DcMotorSimple.Direction RIGHT_INTAKE_SERVO_DIRECTION =
            DcMotorSimple.Direction.REVERSE;
    public static final DcMotorSimple.Direction WINDMILL_SERVO_DIRECTION =
            DcMotorSimple.Direction.REVERSE;
    public static final DcMotor.RunMode LAUNCHER_RUN_MODE = DcMotor.RunMode.RUN_USING_ENCODER;

    // Vitesse du lanceur en ticks d’encodeur par seconde.
    public static final int LAUNCHER_TARGET_VELOCITY = 1250;
    public static final int LAUNCHER_MIN_FEED_VELOCITY = 1200;

    // Réglages PIDF du lanceur.
    public static final double LAUNCHER_PIDF_P = 40;
    public static final double LAUNCHER_PIDF_I = 0;
    public static final double LAUNCHER_PIDF_D = 0;
    public static final double LAUNCHER_PIDF_F = 12.5;

    // Puissances appliquées pendant l’alimentation et à l’arrêt.
    public static final double WINDMILL_FEED_POWER = -1.0;
    public static final double INTAKE_FEED_BOOST = 0.5;
    public static final double ZERO_POWER = 0.0;
}
