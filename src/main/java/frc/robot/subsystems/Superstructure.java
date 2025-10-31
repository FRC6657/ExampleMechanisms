package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.flywheel.Flywheel;
import frc.robot.subsystems.flywheel.FlywheelConstants.FlywheelSetpoint;
import frc.robot.subsystems.roller.SimpleRoller;
import frc.robot.subsystems.roller.SimpleRollerConstants.RollerSetpoint;
import frc.robot.subsystems.rotary.Rotary;
import frc.robot.subsystems.rotary.RotaryConstants.RotarySetpoint;

public class Superstructure {

  Elevator elevator;
  Flywheel flywheel;
  Rotary rotary;
  SimpleRoller roller;

  public Superstructure(Elevator elevator, Flywheel flywheel, Rotary rotary, SimpleRoller roller) {
    this.elevator = elevator;
    this.flywheel = flywheel;
    this.rotary = rotary;
    this.roller = roller;
  }

  // Example command to deploy an intake where you have a pivot and a roller.
  public Command deployIntake() {
    return Commands.parallel(
        rotary.changeSetpoint(RotarySetpoint.kIntake), roller.changeSetpoint(RollerSetpoint.kIn));
  }

  // Example sequence. This simulates what a shoot command might look like.
  // It starts the flywheel spinning and waits until its ready to put the piece through the
  // flywheel.
  // After that it runs the roller out to shoot the piece, then stops the roller and flywheel.
  public Command shootPiece() {
    return Commands.sequence(
        flywheel.changeSetpoint(FlywheelSetpoint.kScore),
        Commands.waitUntil(flywheel::atSetpoint),
        roller.changeSetpoint(RollerSetpoint.kOut),
        Commands.waitSeconds(1),
        roller.changeSetpoint(RollerSetpoint.kOff),
        flywheel.changeSetpoint(FlywheelSetpoint.kOff));
  }
}
