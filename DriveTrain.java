package org.firstinspires.ftc.teamcode.BioBuzz.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.BioBuzz.Constants.RobotConstants;

/** Gère les moteurs et la conduite arcade du robot. */
public class DriveTrain {
    private final DcMotor leftDrive;
    private final DcMotor rightDrive;
    private double leftPower;
    private double rightPower;

    public DriveTrain(HardwareMap hardwareMap) {
        leftDrive = hardwareMap.get(DcMotor.class, RobotConstants.LEFT_DRIVE_NAME);
        rightDrive = hardwareMap.get(DcMotor.class, RobotConstants.RIGHT_DRIVE_NAME);

        leftDrive.setDirection(RobotConstants.LEFT_DRIVE_DIRECTION);
        rightDrive.setDirection(RobotConstants.RIGHT_DRIVE_DIRECTION);
        leftDrive.setZeroPowerBehavior(RobotConstants.DRIVE_ZERO_POWER_BEHAVIOR);
        rightDrive.setZeroPowerBehavior(RobotConstants.DRIVE_ZERO_POWER_BEHAVIOR);
    }

    public void drive(double forward, double rotate) {
        leftPower = forward + rotate;
        rightPower = forward - rotate;
        leftDrive.setPower(leftPower);
        rightDrive.setPower(rightPower);
    }

    public void stop() {
        drive(RobotConstants.ZERO_POWER, RobotConstants.ZERO_POWER);
    }

    public double getLeftPower() {
        return leftPower;
    }

    public double getRightPower() {
        return rightPower;
    }
}
