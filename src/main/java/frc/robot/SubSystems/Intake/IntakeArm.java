// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.SubSystems.Intake;



import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeArm extends SubsystemBase {
  
  private final DigitalInput beamBraker;
  private final TalonFX IntakeArmMotor;

  private final TalonFXConfiguration intakeArmMotorConfig;

  private final StatusSignal<Voltage> voltageSignal;
  private final StatusSignal<Angle> PositionSignal;
  
  
  public IntakeArm() {
   
    
    beamBraker = new DigitalInput(3);

    IntakeArmMotor = new TalonFX(5);

    intakeArmMotorConfig = new TalonFXConfiguration();
    intakeArmMotorConfig.Feedback.SensorToMechanismRatio = IntakeArmConstants.GEAR;
    intakeArmMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    IntakeArmMotor.getConfigurator().apply(intakeArmMotorConfig);

   
    voltageSignal = IntakeArmMotor.getMotorVoltage();
    PositionSignal = IntakeArmMotor.getPosition();    

    //PID
    TalonFXConfiguration cfg = new TalonFXConfiguration();
    cfg.Slot0.kP = 0.1;
    cfg.Slot0.kI = 0.0;
    cfg.Slot0.kD = 0.0;
    IntakeArmMotor.getConfigurator().apply(cfg);
    }


    public void setAngle(double angleDegrees) {
      double rotations = angleDegrees / 360.0;
      IntakeArmMotor.setPosition(rotations);
  }
  

  public void setMotorVoltage(double Volts){
    IntakeArmMotor.setVoltage(Volts);
  }
  
  public double getCurrentPosition() {
      return PositionSignal.getValueAsDouble() *360;  
  }

  public void openArm() {
    IntakeArmMotor.setPosition(90.0);
}

public void closeArm(){
  IntakeArmMotor.setPosition(0.00);
}

//beamBraker
public boolean isBallDetected() {
  return !beamBraker.get(); 
}

  



  @Override
  public void periodic() {
   BaseStatusSignal.refreshAll(voltageSignal);
  }
}
