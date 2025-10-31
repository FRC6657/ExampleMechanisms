package frc.robot.subsystems.flywheel;

import frc.robot.subsystems.flywheel.FlywheelConstants.FlywheelSetpoint;
import org.littletonrobotics.junction.AutoLog;

public interface FlywheelIO {

  @AutoLog
  public static class FlywheelIOInputs {
    public double motorVoltage = 0.0; // Volts
    public double motorCurrent = 0.0; // Amps
    public double motorVelocity = 0.0; // RPM
    public double velocitySetpoint = 0.0; // RPM/s
  }

  public default void updateInputs(FlywheelIOInputs inputs) {}

  public default void changeSetpoint(FlywheelSetpoint newSetpoint) {}
}
