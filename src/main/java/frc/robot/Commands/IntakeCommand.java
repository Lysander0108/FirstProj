// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotMode;
import frc.robot.SubSystems.Intake.IntakeArm;
import frc.robot.SubSystems.Intake.IntakeRoller;
import frc.robot.SubSystems.Shooter.Shooter;
import frc.robot.SubSystems.Transfer.Transfer;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class IntakeCommand extends Command {
  /** Creates a new IntakeComm. */
  private final IntakeArm intakeArm;
  private final IntakeRoller intakeRoller;
  private final Transfer transfer;
  private final Shooter shooter;

  public IntakeCommand(IntakeArm intakeArm, IntakeRoller intakeRoller, Transfer transfer, Shooter shooter) {
    this.intakeArm = intakeArm;
    this.intakeRoller = intakeRoller;
    this.transfer = transfer;
    this.shooter = shooter;
    addRequirements(intakeArm, intakeRoller, transfer, shooter);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    RobotMode.setCurrentMode(RobotMode.Mode.INTAKE);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    int balls = transfer.getBallCount();

    if (balls < 2) {

      intakeArm.openArm();
      intakeRoller.setMotorVoltage(6.0);
      transfer.setMotorVoltage(6.0);
    } else {

      intakeArm.closeArm();
      intakeRoller.setMotorVoltage(0.0);
      transfer.setMotorVoltage(0.0);
      shooter.setMotorVoltage(10.0);
      
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    intakeRoller.setMotorVoltage(0.0);
    transfer.setMotorVoltage(0.0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
