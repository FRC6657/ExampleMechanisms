package frc.robot.subsystems.rotary;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.MathUtil;
import frc.robot.subsystems.rotary.RotaryConstants.RotarySetpoint;

public class RotaryIO_Real implements RotaryIO {

  private TalonFX motor;
  private MotionMagicVoltage setpoint = new MotionMagicVoltage(0); // Mechanism Rotations

  public RotaryIO_Real() {

    // Motor Initialization
    motor = new TalonFX(RotaryConstants.kMotorCANID);
    motor.getConfigurator().apply(RotaryConstants.kMotorConfig);

    // Optimize Can Bus Utilization
    var motorVoltageSignal = motor.getMotorVoltage();
    var motorCurrentSignal = motor.getSupplyCurrent();
    var motorPositionSignal = motor.getPosition();
    var motorVelocitySignal = motor.getVelocity();
    var motorAccelerationSignal = motor.getAcceleration();

    motorVoltageSignal.setUpdateFrequency(50);
    motorCurrentSignal.setUpdateFrequency(50);
    motorPositionSignal.setUpdateFrequency(50);
    motorVelocitySignal.setUpdateFrequency(50);
    motorAccelerationSignal.setUpdateFrequency(50);

    motor.optimizeBusUtilization();
  }

  @Override
  public void updateInputs(SimpleRotaryIOInputs inputs) {

    motor.setControl(setpoint);

    // Update inputs
    inputs.motorVoltage = motor.getMotorVoltage().getValueAsDouble();
    inputs.motorCurrent = motor.getSupplyCurrent().getValueAsDouble();
    inputs.motorPosition =
        motor.getPosition().getValueAsDouble() * 360; // Convert rotations to degrees
    inputs.motorVelocity = motor.getVelocity().getValueAsDouble() * 360; // Convert rps to dps
    inputs.motorAcceleration =
        motor.getAcceleration().getValueAsDouble() * 360; // Convert rps^2 to dps^2
    inputs.positionSetpoint = setpoint.Position * 360; // Convert rotations to degrees
  }

  @Override
  public void changeSetpoint(RotarySetpoint newSetpoint) {
    var degrees =
        MathUtil.clamp(newSetpoint.degrees, RotaryConstants.kMinAngle, RotaryConstants.kMaxAngle);
    setpoint.Position = degrees / 360.0; // Convert degrees to rotations
  }
}
