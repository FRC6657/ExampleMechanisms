package frc.robot.subsystems.rotary;

import frc.robot.subsystems.rotary.RotaryConstants.RotarySetpoint;
import org.littletonrobotics.junction.AutoLog;

public interface RotaryIO {

  @AutoLog
  public static class SimpleRotaryIOInputs {
    public double motorVoltage = 0.0; // Volts
    public double motorCurrent = 0.0; // Amps
    public double motorPosition = 0.0; // Degrees
    public double motorVelocity = 0.0; // Degrees per Second
    public double motorAcceleration = 0.0; // Degrees per Second Squared
    public double positionSetpoint = 0.0; // Degrees
  }

  public default void updateInputs(SimpleRotaryIOInputs inputs) {}

  public default void changeSetpoint(RotarySetpoint newSetpoint) {}
}
