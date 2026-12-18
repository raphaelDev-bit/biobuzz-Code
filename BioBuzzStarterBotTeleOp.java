/*   MIT License
 *   Copyright (c) [2026] [Base 10 Assets, LLC]
 *
 *   Permission is hereby granted, free of charge, to any person obtaining a copy
 *   of this software and associated documentation files (the "Software"), to deal
 *   in the Software without restriction, including without limitation the rights
 *   to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 *   copies of the Software, and to permit persons to whom the Software is
 *   furnished to do so, subject to the following conditions:
 *
 *   The above copyright notice and this permission notice shall be included in all
 *   copies or substantial portions of the Software.
 *
 *   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 *   IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 *   FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 *   AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 *   LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *   OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 *   SOFTWARE.
 */

package org.firstinspires.ftc.teamcode.BioBuzz.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.BioBuzz.Constants.RobotConstants;
import org.firstinspires.ftc.teamcode.BioBuzz.Subsystems.DriveTrain;
import org.firstinspires.ftc.teamcode.BioBuzz.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.BioBuzz.Subsystems.Launcher;

/** OpMode de conduite : lit les commandes et coordonne les sous-systèmes. */
@TeleOp(name = RobotConstants.OPMODE_NAME, group = RobotConstants.OPMODE_GROUP)
public class BioBuzzStarterBotTeleOp extends OpMode {
    private DriveTrain driveTrain;
    private Intake intake;
    private Launcher launcher;

    @Override
    public void init() {
        driveTrain = new DriveTrain(hardwareMap);
        intake = new Intake(hardwareMap);
        launcher = new Launcher(hardwareMap);
        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void loop() {
        driveTrain.drive(-gamepad1.left_stick_y, gamepad1.right_stick_x);

        double intakePower = gamepad1.right_trigger - gamepad1.left_trigger;
        intakePower = launcher.update(gamepad1.right_bumper, intakePower);
        intake.setPower(intakePower);

        telemetry.addData("Motors", "left (%.2f), right (%.2f)",
                driveTrain.getLeftPower(), driveTrain.getRightPower());
        telemetry.addData("Launcher velocity", "%.0f ticks/s", launcher.getVelocity());
    }

    @Override
    public void stop() {
        if (driveTrain != null) {
            driveTrain.stop();
        }
        if (intake != null) {
            intake.stop();
        }
        if (launcher != null) {
            launcher.stop();
        }
    }
}
