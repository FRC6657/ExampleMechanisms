// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.Superstructure;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorConstants.ElevatorSetpoint;
import frc.robot.subsystems.elevator.ElevatorIO_Sim;
import frc.robot.subsystems.flywheel.Flywheel;
import frc.robot.subsystems.flywheel.FlywheelConstants.FlywheelSetpoint;
import frc.robot.subsystems.flywheel.FlywheelIO_Sim;
import frc.robot.subsystems.roller.SimpleRoller;
import frc.robot.subsystems.roller.SimpleRollerConstants.RollerSetpoint;
import frc.robot.subsystems.roller.SimpleRollerIO_Sim;
import frc.robot.subsystems.rotary.Rotary;
import frc.robot.subsystems.rotary.RotaryConstants.RotarySetpoint;
import frc.robot.subsystems.rotary.RotaryIO_Sim;
import org.littletonrobotics.junction.LoggedRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;

public class Robot extends LoggedRobot {

  public CommandXboxController driver = new CommandXboxController(0);

  private SimpleRoller roller = new SimpleRoller(new SimpleRollerIO_Sim());
  private Rotary rotary = new Rotary(new RotaryIO_Sim());
  private Flywheel flywheel = new Flywheel(new FlywheelIO_Sim());
  private Elevator elevator = new Elevator(new ElevatorIO_Sim());

  private Superstructure superstructure = new Superstructure(elevator, flywheel, rotary, roller);

  public Robot() {
    Logger.recordMetadata("Arborbotics", "ExampleMechanisms");
    Logger.addDataReceiver(new NT4Publisher());

    driver
        .a()
        .onTrue(roller.changeSetpoint(RollerSetpoint.kIn))
        .onFalse(roller.changeSetpoint(RollerSetpoint.kOff));

    driver
        .b()
        .onTrue(rotary.changeSetpoint(RotarySetpoint.kScore2))
        .onFalse(rotary.changeSetpoint(RotarySetpoint.kHome));

    driver
        .y()
        .onTrue(flywheel.changeSetpoint(FlywheelSetpoint.kScore))
        .onFalse(flywheel.changeSetpoint(FlywheelSetpoint.kOff));

    driver
        .x()
        .onTrue(elevator.changeSetpoint(ElevatorSetpoint.kScore1))
        .onFalse(elevator.changeSetpoint(ElevatorSetpoint.kHome));

    driver
        .rightTrigger()
        .whileTrue(superstructure.shootPiece())
        .onFalse(
            Commands.parallel(
                roller.changeSetpoint(RollerSetpoint.kOff),
                flywheel.changeSetpoint(FlywheelSetpoint.kOff)));

    Logger.start();
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }
}
