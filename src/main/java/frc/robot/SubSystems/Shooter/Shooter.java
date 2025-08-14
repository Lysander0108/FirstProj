// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.SubSystems.Shooter;






import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {

  private final StatusSignal<Voltage> voltageSignalOne;
  private final StatusSignal<Voltage> voltageSignalTwo;

  private final StatusSignal<AngularVelocity> velocitySignalOne;
  private final StatusSignal<AngularVelocity> velocitySignalTwo;

  private final TalonFX ShooterMotorOne;
  private final TalonFX ShooterMotorTwo;

  private final TalonFXConfiguration ShooterMotorOneConfig;
  private final TalonFXConfiguration ShooterMotorTwoConfig;

  public Shooter() {

    

    ShooterMotorOne = new TalonFX(10);
    ShooterMotorTwo = new TalonFX(12);

    ShooterMotorOneConfig = new TalonFXConfiguration();
    ShooterMotorTwoConfig = new TalonFXConfiguration();

    ShooterMotorOneConfig.Feedback.SensorToMechanismRatio = ShooterConstants.GEAR;
    ShooterMotorTwoConfig.Feedback.SensorToMechanismRatio = ShooterConstants.GEAR;

    ShooterMotorOneConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    ShooterMotorTwoConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    ShooterMotorOne.getConfigurator().apply(ShooterMotorOneConfig);
    ShooterMotorTwo.getConfigurator().apply(ShooterMotorTwoConfig);

    voltageSignalOne = ShooterMotorOne.getMotorVoltage();
    voltageSignalTwo = ShooterMotorTwo.getMotorVoltage();

    velocitySignalOne = ShooterMotorOne.getVelocity();
    velocitySignalTwo = ShooterMotorOne.getVelocity();

  
  }


  public double getAverageRPM() {
    double vel1 = velocitySignalOne.getValueAsDouble(); 
    double vel2 = velocitySignalTwo.getValueAsDouble();

    double rpm1 = vel1 * 600 / 2048;
    double rpm2 = vel2 * 600 / 2048;

    return (rpm1 + rpm2) / 2.0;
}
 
public void setRPM(double targetRPM) {
  double maxRPM = 6380.0; 
  double voltageFraction = (targetRPM / maxRPM) * 12.0; 

  ShooterMotorOne.setVoltage(voltageFraction);
  ShooterMotorTwo.setVoltage(voltageFraction);
}


  public void setMotorVoltage(double Volts){
    ShooterMotorOne.setVoltage(Volts);
    ShooterMotorTwo.setVoltage(Volts);
  }
  
  


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    BaseStatusSignal.refreshAll(voltageSignalOne, voltageSignalTwo);
  }
}
