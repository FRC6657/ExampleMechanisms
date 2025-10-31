// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.roller;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.system.plant.DCMotor;

/** Add your docs here. */
public class SimpleRollerConstants {

  // System Information

  public static final DCMotor kMotor = DCMotor.getFalcon500(1);
  public static final double kGearRatio = (24d / 11);

  // Motor Configuration Information

  public static final int kMotorCANID = 1;

  public static final TalonFXConfiguration kMotorConfig =
      new TalonFXConfiguration()
          .withMotorOutput(
              new MotorOutputConfigs()
                  .withInverted(InvertedValue.CounterClockwise_Positive)
                  .withNeutralMode(NeutralModeValue.Coast))
          .withCurrentLimits(
              new CurrentLimitsConfigs()
                  .withSupplyCurrentLimit(20)
                  .withStatorCurrentLimit(40)
                  .withSupplyCurrentLimitEnable(true)
                  .withStatorCurrentLimitEnable(true));

  // Setpoints

  public static enum RollerSetpoint {
    kOff(0.0),
    kIn(6),
    kOut(-12);

    public final double voltage;

    private RollerSetpoint(double voltage) {
      this.voltage = voltage;
    }
  }
}
