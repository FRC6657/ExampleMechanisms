package frc.robot.subsystems.flywheel;

import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.subsystems.flywheel.FlywheelConstants.FlywheelSetpoint;

public class FlywheelIO_Sim implements FlywheelIO {

  private TalonFX motor;
  private VelocityVoltage setpoint = new VelocityVoltage(0); // Mechanism RPS

  private DCMotorSim motorModel =
      new DCMotorSim(
          LinearSystemId.createDCMotorSystem(
              FlywheelConstants.kMotor, 0.001, FlywheelConstants.kGearRatio),
          FlywheelConstants.kMotor);

  public FlywheelIO_Sim() {

    // Motor Initialization
    motor = new TalonFX(FlywheelConstants.kMotorCANID);
    motor.getConfigurator().apply(FlywheelConstants.kMotorConfig);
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

    // Simulate motor
    var motorSim = motor.getSimState();
    motorSim.setSupplyVoltage(12);
    motorModel.setInputVoltage(motorSim.getMotorVoltage());
    motorModel.update(0.02);
    motorSim.setRawRotorPosition(
        motorModel.getAngularPosition().times(FlywheelConstants.kGearRatio));
    motorSim.setRotorVelocity(motorModel.getAngularVelocity().times(FlywheelConstants.kGearRatio));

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
