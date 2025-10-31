package frc.robot.subsystems.roller;

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.subsystems.roller.SimpleRollerConstants.RollerSetpoint;

public class SimpleRollerIO_Real implements SimpleRollerIO {

  private TalonFX motor;
  private VoltageOut setpoint = new VoltageOut(0);

  public SimpleRollerIO_Real() {

    // Motor Initialization
    motor = new TalonFX(SimpleRollerConstants.kMotorCANID);
    motor.getConfigurator().apply(SimpleRollerConstants.kMotorConfig);

    // Optimize Can Bus Utilization
    var motorVoltageSignal = motor.getMotorVoltage();
    var motorCurrentSignal = motor.getSupplyCurrent();
    motorVoltageSignal.setUpdateFrequency(50);
    motorCurrentSignal.setUpdateFrequency(50);
    motor.optimizeBusUtilization();
  }

  @Override
  public void updateInputs(SimpleRollerIOInputs inputs) {

    // Apply setpoints
    motor.setControl(setpoint);

    // Update inputs
    inputs.motorVoltage = motor.getMotorVoltage().getValueAsDouble();
    inputs.motorCurrent = motor.getSupplyCurrent().getValueAsDouble();
  }

  @Override
  public void changeSetpoint(RollerSetpoint newSetpoint) {
    setpoint.Output = newSetpoint.voltage; // Set desired voltage
  }
}
