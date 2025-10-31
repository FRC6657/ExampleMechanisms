package frc.robot.subsystems.roller;

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.subsystems.roller.SimpleRollerConstants.RollerSetpoint;

public class SimpleRollerIO_Sim implements SimpleRollerIO {

  private TalonFX motor;
  private VoltageOut setpoint = new VoltageOut(0);

  private DCMotorSim motorModel =
      new DCMotorSim(
          LinearSystemId.createDCMotorSystem(
              SimpleRollerConstants.kMotor, 0.0001, SimpleRollerConstants.kGearRatio),
          SimpleRollerConstants.kMotor);

  public SimpleRollerIO_Sim() {

    // Motor Initialization
    motor = new TalonFX(SimpleRollerConstants.kMotorCANID);
    motor.getConfigurator().apply(SimpleRollerConstants.kMotorConfig);
  }

  @Override
  public void updateInputs(SimpleRollerIOInputs inputs) {

    // Apply setpoints
    motor.setControl(setpoint);

    // Simulate motor
    var motorSim = motor.getSimState();
    motorSim.setSupplyVoltage(12);
    motorModel.setInputVoltage(motorSim.getMotorVoltage());
    motorModel.update(0.02);
    motorSim.setRawRotorPosition(
        motorModel.getAngularPosition().times(SimpleRollerConstants.kGearRatio));
    motorSim.setRotorVelocity(
        motorModel.getAngularVelocity().times(SimpleRollerConstants.kGearRatio));

    // Update inputs
    inputs.motorVoltage = motor.getMotorVoltage().getValueAsDouble();
    inputs.motorCurrent = motor.getSupplyCurrent().getValueAsDouble();
  }

  @Override
  public void changeSetpoint(RollerSetpoint newSetpoint) {
    setpoint.Output = newSetpoint.voltage;
  }
}
