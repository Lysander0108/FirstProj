// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.SubSystems.Transfer;

import com.MAutils.Logger.MALog;
import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Transfer extends SubsystemBase {

  private final DigitalInput beamBraker1;
  private final DigitalInput beamBraker2;

  private final StatusSignal<Voltage> voltageSignal;

  private final TalonFX TransferMotor;
  private final TalonFXConfiguration TransferMotorConfig;

  public Transfer() {

    TransferMotor = new TalonFX(8);
    beamBraker1 = new DigitalInput(1);
    beamBraker2 = new DigitalInput(2);

    TransferMotorConfig = new TalonFXConfiguration();
    TransferMotorConfig.Feedback.SensorToMechanismRatio = TransferConstants.GEAR;
    TransferMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    TransferMotor.getConfigurator().apply(TransferMotorConfig);

    voltageSignal = TransferMotor.getMotorVoltage();

  }

  // beamBraker
  public boolean isBallDetected1() {
    return !beamBraker1.get();
  }

  public boolean isBallDetected2() {
    return !beamBraker2.get();
  }

  public void setMotorVoltage(double voltage) {
    TransferMotor.setVoltage(voltage);
  }

  public int getBallCount() {
    int count = 0;

    if (!beamBraker1.get()) {
      count++;
    }
    if (!beamBraker2.get()) {
      count++;
    }

    return count;
  }

  public boolean isBallDetected() {
    return getBallCount() > 0;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    BaseStatusSignal.refreshAll(voltageSignal);

    int BallCount = getBallCount();
    MALog.log("subsystems/Transfer/BallCount()", BallCount);

  }
}
