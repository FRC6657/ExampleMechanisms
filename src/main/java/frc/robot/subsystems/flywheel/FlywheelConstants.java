// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.flywheel;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.util.Units;

/** Add your docs here. */
public class FlywheelConstants {

  // System Information

  public static final DCMotor kMotor = DCMotor.getFalcon500(1);
  public static final double kGearRatio =
      (1d / 1.5); // Flywheels can sometimes be geared up, pay attention to this!

  public static final double kMinRPM = 0.0;
  public static final double kMaxRPM =
      Units.radiansPerSecondToRotationsPerMinute(kMotor.freeSpeedRadPerSec) * (1.0 / kGearRatio);

  public static final double kRPMTolerance = 100.0;

  // Motor Configuration Information

  public static final int kMotorCANID = 3;

  public static final TalonFXConfiguration kMotorConfig =
      new TalonFXConfiguration()
          .withMotorOutput(
              new MotorOutputConfigs()
                  .withInverted(InvertedValue.CounterClockwise_Positive)
                  .withNeutralMode(NeutralModeValue.Coast))
          .withFeedback(new FeedbackConfigs().withSensorToMechanismRatio(kGearRatio))
          .withSlot0(new Slot0Configs().withKP(10)) // Example Values Only Needs Tuning
          .withCurrentLimits(
              new CurrentLimitsConfigs()
                  .withSupplyCurrentLimit(40)
                  .withStatorCurrentLimit(60)
                  .withSupplyCurrentLimitEnable(true)
                  .withStatorCurrentLimitEnable(true));

  // Setpoints

  public static enum FlywheelSetpoint {
    kOff(0.0),
    kIdle(500.0),
    kScore(3000.0);

    public final double rpm;

    private FlywheelSetpoint(double rpm) {
      this.rpm = rpm;
    }
  }
}
