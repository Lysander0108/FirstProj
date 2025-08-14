// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotMode;
import frc.robot.SubSystems.Intake.IntakeArm;
import frc.robot.SubSystems.Shooter.Shooter;
import frc.robot.SubSystems.Transfer.Transfer;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class ShootAndCollectCommand extends Command {
  /** Creates a new ShootAndCollect. */
  private final Shooter shooter;
  private final IntakeArm intakeArm;
  private final Transfer transfer;
  public ShootAndCollectCommand(Shooter shooter, Transfer transfer, IntakeArm intakeArm) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.transfer = transfer;
    this.intakeArm = intakeArm;
    this.shooter = shooter;
    addRequirements(intakeArm, shooter, transfer);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    RobotMode.setCurrentMode(RobotMode.Mode.COLLECT_AND_SHOOT);
    intakeArm.openArm();

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    shooter.setMotorVoltage(11);

    shooter.setRPM(5000);
    if(shooter.getAverageRPM() == 5000 ){
      transfer.setMotorVoltage(6);
    }
    if(transfer.getBallCount() < 2){
      transfer.setMotorVoltage(6);
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    intakeArm.setMotorVoltage(0);
    transfer.setMotorVoltage(0);
    shooter.setMotorVoltage(0);
    intakeArm.closeArm();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
