// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.PS5Controller;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.Commands.IntakeCommand;
import frc.robot.Commands.ShootAndCollectCommand;
import frc.robot.Commands.ShooterCommand;
import frc.robot.Commands.driveTrainCommand;
import frc.robot.SubSystems.DriveTrain.DriveTrain;
import frc.robot.SubSystems.Intake.IntakeArm;
import frc.robot.SubSystems.Intake.IntakeRoller;
import frc.robot.SubSystems.Shooter.Shooter;
import frc.robot.SubSystems.Transfer.Transfer;

public class RobotContainer {

  private final Joystick ps5Controller;
  private final IntakeArm intakeArm;
  private final Shooter shooter;
  private final Transfer transfer;
  private final IntakeRoller intakeRoller;
  private final DriveTrain driveTrain;

  public RobotContainer() {
    ps5Controller = new Joystick(1);
    intakeArm = new IntakeArm();
    shooter = new Shooter();
    transfer = new Transfer();
    intakeRoller = new IntakeRoller();
    driveTrain = new DriveTrain();
    configureButtonBindings();
  }

  private void configureButtonBindings() {

    // triggers should be there
    new JoystickButton(ps5Controller, PS5Controller.Button.kTriangle.value)
        .onTrue(new IntakeCommand(intakeArm, intakeRoller, transfer, shooter));

    new JoystickButton(ps5Controller, PS5Controller.Button.kCircle.value)
        .onTrue(new ShooterCommand(shooter, transfer));

    new JoystickButton(ps5Controller, PS5Controller.Button.kL2.value)
        .whileTrue(new ShootAndCollectCommand(shooter, transfer, intakeArm));

        driveTrain.setDefaultCommand(
    new driveTrainCommand(driveTrain, ps5Controller));

    

  }

  public Joystick getPs5Controller() {
    return ps5Controller;

  }

  public double getRightY() {
    return ps5Controller.getRawAxis(5);
  }

  public double getLeftY() {
    // Left stick Y axis is usually axis 1
    return ps5Controller.getRawAxis(1);
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
