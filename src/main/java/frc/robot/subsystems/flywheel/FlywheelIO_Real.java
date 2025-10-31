package frc.robot.subsystems.flywheel;

import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.MathUtil;
import frc.robot.subsystems.flywheel.FlywheelConstants.FlywheelSetpoint;

public class FlywheelIO_Real implements FlywheelIO {

  private TalonFX motor;
  private VelocityVoltage setpoint = new VelocityVoltage(0); // Mechanism RPS

  public FlywheelIO_Real() {

    // Motor Initialization
    motor = new TalonFX(FlywheelConstants.kMotorCANID);
    motor.getConfigurator().apply(FlywheelConstants.kMotorConfig);

    // Optimize Can Bus Utilization
    var motorVoltageSignal = motor.getMotorVoltage();
    var motorCurrentSignal = motor.getSupplyCurrent();
    var motorVelocitySignal = motor.getVelocity();
    var motorAccelerationSignal = motor.getAcceleration();

    motorVoltageSignal.setUpdateFrequency(50);
    motorCurrentSignal.setUpdateFrequency(50);
    motorVelocitySignal.setUpdateFrequency(50);
    motorAccelerationSignal.setUpdateFrequency(50);

    motor.optimizeBusUtilization();
  }

  @Override
  public void updateInputs(FlywheelIOInputs inputs) {

    // Apply setpoint
    if (setpoint.Velocity == 0) {
      motor.setControl(
          new VoltageOut(0)); // Flywheel will naturally slow down if no power is applied
    } else {
      motor.setControl(setpoint);
    }

    // Update inputs
    inputs.motorVoltage = motor.getMotorVoltage().getValueAsDouble();
    inputs.motorCurrent = motor.getSupplyCurrent().getValueAsDouble();
    inputs.motorVelocity = motor.getVelocity().getValueAsDouble() * 60; // Convert rps to rpm
    inputs.velocitySetpoint = setpoint.Velocity * 60; // Convert rps to rpm
  }

  @Override
  public void changeSetpoint(FlywheelSetpoint newSetpoint) {
    var rpm = MathUtil.clamp(newSetpoint.rpm, FlywheelConstants.kMinRPM, FlywheelConstants.kMaxRPM);
    setpoint.Velocity = rpm / 60.0; // Convert rpm to rps
  }
}
