// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.SubSystems.Intake;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeRoller extends SubsystemBase {

  private final TalonFX IntakeRollerMotor;

  private final TalonFXConfiguration intakeRollerMotorConfig;
  private final StatusSignal<Voltage> voltageSignal;
  private final DigitalInput beamBraker;

  public IntakeRoller() {

    beamBraker = new DigitalInput(3);
    IntakeRollerMotor = new TalonFX(3);

    intakeRollerMotorConfig = new TalonFXConfiguration();
    intakeRollerMotorConfig.Feedback.SensorToMechanismRatio = IntakeRollerConstants.GEAR;
    intakeRollerMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    IntakeRollerMotor.getConfigurator().apply(intakeRollerMotorConfig);

    voltageSignal = IntakeRollerMotor.getMotorVoltage();
  }

  // beamBraker
  public boolean isBallDetected() {
    return !beamBraker.get();
  }


  public void setMotorVoltage(double voltage) {
    IntakeRollerMotor.setVoltage(voltage);
  }

  @Override
  public void periodic() {
    BaseStatusSignal.refreshAll(voltageSignal);
  }
}
