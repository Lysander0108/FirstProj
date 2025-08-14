package frc.robot.Commands;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.SubSystems.DriveTrain.DriveTrain;

public class driveTrainCommand extends Command {
    private final DriveTrain driveTrain;
    private final Joystick psController;

    /** Creates a new driveTrainCommand. */
    public driveTrainCommand(DriveTrain driveTrain, Joystick psController) {
        this.driveTrain = driveTrain;
        this.psController = psController; 
        addRequirements(driveTrain);
    }

    @Override
    public void initialize() {}

    @Override
    public void execute() {
        // Read Y axes from joystick
        double leftY = psController.getRawAxis(1);  // Left stick Y
        double rightY = psController.getRawAxis(5); // Right stick Y

        // Convert -1 to 1 range to voltage (-12V to 12V)
        double leftVoltage = leftY * 12.0;
        double rightVoltage = rightY * 12.0;

        // Set voltages for each side
        driveTrain.setMotorVoltageLeft(leftVoltage);
        driveTrain.setMotorVoltageRight(rightVoltage);
    }

    @Override
    public void end(boolean interrupted) {}

    @Override
    public boolean isFinished() {
        return false;
    }
}
