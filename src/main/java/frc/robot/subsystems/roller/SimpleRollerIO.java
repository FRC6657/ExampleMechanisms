package frc.robot.subsystems.roller;

import frc.robot.subsystems.roller.SimpleRollerConstants.RollerSetpoint;
import org.littletonrobotics.junction.AutoLog;

public interface SimpleRollerIO {

  @AutoLog
  public static class SimpleRollerIOInputs {
    public double motorVoltage = 0.0; // Volts
    public double motorCurrent = 0.0; // Amps
  }

  public default void updateInputs(SimpleRollerIOInputs inputs) {}

  public default void changeSetpoint(RollerSetpoint newSetpoint) {}
}
