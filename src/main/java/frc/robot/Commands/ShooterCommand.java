package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotMode;
import frc.robot.SubSystems.Shooter.Shooter;
import frc.robot.SubSystems.Transfer.Transfer;

public class ShooterCommand extends Command {

  private final Shooter shooter;
  private final Transfer transfer;

  public ShooterCommand(Shooter shooter, Transfer transfer) {
    this.transfer = transfer;
    this.shooter = shooter;
    addRequirements(shooter, transfer);
  }

  @Override
  public void initialize() {
    RobotMode.setCurrentMode(RobotMode.Mode.SHOOT);
  }

  @Override
  public void execute() {
    if (transfer.isBallDetected()) {
      shooter.setMotorVoltage(11);
      shooter.setRPM(5000);
      double averageRPM = shooter.getAverageRPM();

      if (averageRPM >= 5000) {
        transfer.setMotorVoltage(6.0);
      } else {
        transfer.setMotorVoltage(0);
      }
    } else {
      shooter.setMotorVoltage(0);
      transfer.setMotorVoltage(0);
    }
  }

  @Override
  public void end(boolean interrupted) {
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
