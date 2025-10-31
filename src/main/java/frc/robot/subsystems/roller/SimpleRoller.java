// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.roller;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.roller.SimpleRollerConstants.RollerSetpoint;
import org.littletonrobotics.junction.Logger;

public class SimpleRoller extends SubsystemBase {

  private SimpleRollerIO io;
  private SimpleRollerIOInputsAutoLogged inputs = new SimpleRollerIOInputsAutoLogged();

  public SimpleRoller(SimpleRollerIO io) {
    this.io = io;
  }

  public Command changeSetpoint(RollerSetpoint setpoint) {
    return runOnce(() -> io.changeSetpoint(setpoint));
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("SimpleRoller/", inputs);
  }
}
