# Simple Rotary Example

Example of a subsystem that has a rotationally controled mechansim. For the sake of example this subsystem is intended to start at 0 degrees and has a motion range of 0 to 120 degrees.

# Values to Tune

## CAN ID
Self explanatory, just the CAN ID of the motor.

## Inverted Value
Value should be set to make the polarity make sense, whichever direction "positive speed" makes sense to be in. Usually a piece being shot should be positive rpm.

## Current Limits
Current limit should usually be around 40 for maximum spinup time.

## Gear Ratio
The Gear Ratio value is pretty important, check units by setting a fixed low voltage like 4v, and checking the output rpm. Use the motor's base rpm to calculate the expected output rpm. See if it makes sense.

## Motor
Used to set the max rpm, which isnt crazy important but should be made accurate.

## Setpoints
Setpoints are kept in an enum so you can control the subsystem in plain english. Just add the setpoint values you use to the enum with proper naming.
