package frc.robot.subsystems.rotary;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.subsystems.rotary.RotaryConstants.RotarySetpoint;

public class RotaryIO_Sim implements RotaryIO {

  private TalonFX motor;
  private MotionMagicVoltage setpoint = new MotionMagicVoltage(0); // Mechanism Rotations

  private DCMotorSim motorModel =
      new DCMotorSim(
          LinearSystemId.createDCMotorSystem(
              RotaryConstants.kMotor, 0.001, RotaryConstants.kGearRatio),
          RotaryConstants.kMotor);

  public RotaryIO_Sim() {

    // Motor Initialization
    motor = new TalonFX(RotaryConstants.kMotorCANID);
    motor.getConfigurator().apply(RotaryConstants.kMotorConfig);
  }

  @Override
  public void updateInputs(SimpleRotaryIOInputs inputs) {

    // Apply setpoints
    motor.setControl(setpoint);

    // Simulate motor
    var motorSim = motor.getSimState();
    motorSim.setSupplyVoltage(12);
    motorModel.setInputVoltage(motorSim.getMotorVoltage());
    motorModel.update(0.02);
    motorSim.setRawRotorPosition(motorModel.getAngularPosition().times(RotaryConstants.kGearRatio));
    motorSim.setRotorVelocity(motorModel.getAngularVelocity().times(RotaryConstants.kGearRatio));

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
