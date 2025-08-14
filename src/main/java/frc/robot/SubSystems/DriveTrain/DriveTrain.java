
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.SubSystems.DriveTrain;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveTrain extends SubsystemBase {
    private final StatusSignal<Voltage> voltageSignalLeft;
    private final StatusSignal<Voltage> voltaSignalRight;

    

    private final TalonFX DriveTrainMotorRight;
    private final TalonFX DriveTrainMotorleft;

    private final TalonFXConfiguration DriveTrainMotorConfigLeft;
    private final TalonFXConfiguration DriveTrainMotorConfigRight;

    public DriveTrain() {
        DriveTrainMotorRight = new TalonFX(2);
        DriveTrainMotorleft = new TalonFX(3);

        DriveTrainMotorConfigLeft = new TalonFXConfiguration();
        DriveTrainMotorConfigRight = new TalonFXConfiguration();

        DriveTrainMotorConfigLeft.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        DriveTrainMotorConfigRight.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        DriveTrainMotorConfigLeft.Feedback.SensorToMechanismRatio = DriveTrainConstants.GEAR;
        DriveTrainMotorConfigRight.Feedback.SensorToMechanismRatio = DriveTrainConstants.GEAR;

        DriveTrainMotorConfigLeft.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        DriveTrainMotorConfigRight.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        DriveTrainMotorleft.getConfigurator().apply(DriveTrainMotorConfigLeft);
        DriveTrainMotorRight.getConfigurator().apply(DriveTrainMotorConfigRight);

        voltaSignalRight = DriveTrainMotorRight.getMotorVoltage();
        voltageSignalLeft = DriveTrainMotorRight.getMotorVoltage();
    }

   public void setMotorVoltageRight(double Voltage){
    DriveTrainMotorRight.setVoltage(Voltage);
   }

   public final void setMotorVoltageLeft(double Voltage){
    DriveTrainMotorleft.setVoltage(Voltage);
   }
    @Override
    public void periodic() {
        BaseStatusSignal.refreshAll(voltageSignalLeft, voltaSignalRight);
    }
}
