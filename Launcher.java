package org.firstinspires.ftc.teamcode.BioBuzz.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import org.firstinspires.ftc.teamcode.BioBuzz.Constants.RobotConstants;

/** Gère le moteur du lanceur et le servo qui alimente les éléments. */
public class Launcher {
    private final DcMotorEx launcherMotor;
    private final CRServo windmillServo;

    public Launcher(HardwareMap hardwareMap) {
        launcherMotor = hardwareMap.get(DcMotorEx.class, RobotConstants.LAUNCHER_MOTOR_NAME);
        windmillServo = hardwareMap.get(CRServo.class, RobotConstants.WINDMILL_SERVO_NAME);

        launcherMotor.setMode(RobotConstants.LAUNCHER_RUN_MODE);
        launcherMotor.setPIDFCoefficients(
                RobotConstants.LAUNCHER_RUN_MODE,
                new PIDFCoefficients(
                        RobotConstants.LAUNCHER_PIDF_P,
                        RobotConstants.LAUNCHER_PIDF_I,
                        RobotConstants.LAUNCHER_PIDF_D,
                        RobotConstants.LAUNCHER_PIDF_F
                )
        );
        windmillServo.setPower(RobotConstants.ZERO_POWER);
        windmillServo.setDirection(RobotConstants.WINDMILL_SERVO_DIRECTION);
    }

    /** Met à jour le lanceur et retourne la puissance finale demandée à l’intake. */
    public double update(boolean launchButtonPressed, double intakePower) {
        launcherMotor.setVelocity(launchButtonPressed
                ? RobotConstants.LAUNCHER_TARGET_VELOCITY
                : RobotConstants.ZERO_POWER);

        boolean readyToFeed = launchButtonPressed
                && launcherMotor.getVelocity() > RobotConstants.LAUNCHER_MIN_FEED_VELOCITY;
        windmillServo.setPower(readyToFeed
                ? RobotConstants.WINDMILL_FEED_POWER
                : RobotConstants.ZERO_POWER);

        return readyToFeed ? intakePower + RobotConstants.INTAKE_FEED_BOOST : intakePower;
    }

    public double getVelocity() {
        return launcherMotor.getVelocity();
    }

    public void stop() {
        launcherMotor.setVelocity(RobotConstants.ZERO_POWER);
        windmillServo.setPower(RobotConstants.ZERO_POWER);
    }
}
