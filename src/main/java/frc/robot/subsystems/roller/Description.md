# Simple Roller Example

Example of a subsystem that just spins a motor at some basic speed. Nothing fancy like RPM control, just basic configuration and control.

# Values to Tune

## CAN ID
Self explanatory, just the CAN ID of the motor.

## Inverted Value
Value should be set to make the polarity make sense, whichever direction "positive speed" makes sense to be in.

## Current Limits
Rollers generally dont need crazy current limits, anywhere between 10 and 20 is probably fine depending on the system, but change as needed.

## Gear Ratio
The Gear Ratio value isnt super critical here, its only really being used for sim accuracy, but its easy enough to set anyway.

## Motor
Similar story to gear ratio, only used for sim and easy to set.

## Setpoints
Setpoints are kept in an enum so you can control the subsystem in plain english. Just add the setpoint values you use to the enum with proper naming.
