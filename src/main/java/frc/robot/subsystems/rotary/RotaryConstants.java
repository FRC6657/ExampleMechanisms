// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.rotary;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.system.plant.DCMotor;

/** Add your docs here. */
public class RotaryConstants {

  // System Information

  public static final DCMotor kMotor = DCMotor.getFalcon500(1);
  public static final double kGearRatio = (70d / 10) * (70d / 20) * (60d / 15);

  public static final double kMinAngle = 0.0;
  public static final double kMaxAngle = 120.0;
  public static final double kAngleTolerance = 2.0;

  // Motor Configuration Information

  public static final int kMotorCANID = 2;

  public static final TalonFXConfiguration kMotorConfig =
      new TalonFXConfiguration()
          .withMotorOutput(
              new MotorOutputConfigs()
                  .withInverted(InvertedValue.CounterClockwise_Positive)
                  .withNeutralMode(NeutralModeValue.Brake))
          .withFeedback(new FeedbackConfigs().withSensorToMechanismRatio(kGearRatio))
          .withMotionMagic(
              new MotionMagicConfigs() // Example Values Only Needs Tuning
                  .withMotionMagicCruiseVelocity(360d / 360d) // 360 degrees per second
                  .withMotionMagicAcceleration(1080d / 360d) // 1080 degrees per second squared
              )
          .withSlot0(new Slot0Configs().withKP(40)) // Example Values Only Needs Tuning
          .withCurrentLimits(
              new CurrentLimitsConfigs()
                  .withSupplyCurrentLimit(40)
                  .withStatorCurrentLimit(60)
                  .withSupplyCurrentLimitEnable(true)
                  .withStatorCurrentLimitEnable(true));

  // Setpoints

  public static enum RotarySetpoint {
    kHome(0.0),
    kIntake(90.0),
    kScore1(30.0),
    kScore2(120.0);

    public final double degrees;

    private RotarySetpoint(double degrees) {
      this.degrees = degrees;
    }
  }
}
