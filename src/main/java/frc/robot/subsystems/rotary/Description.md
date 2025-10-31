# Simple Rotary Example

Example of a subsystem that has a rotationally controled mechansim. For the sake of example this subsystem is intended to start at 0 degrees and has a motion range of 0 to 120 degrees.

# Values to Tune

## CAN ID
Self explanatory, just the CAN ID of the motor.

## Inverted Value
Value should be set to make the polarity make sense, whichever direction "positive angle" makes sense to be in. Make rotary mechanims mirror the unit circle orientation if you plan on using kG. If you dont need kG make your starting hardstop be 0 degrees with the range of motion being in the positive direction.

## Current Limits
Current limit heavily depends on the mechanism, if its super light you can probably do 20-30, if not maybe 30-40.

## Gear Ratio
The Gear Ratio value is super critical here, make sure its right and check encoder outputs before running anything. Keep this as a formula for the ratio made up of all of the individual reductions this makes it much easier to double check that its right. Be careful to not do integer division on these values. Make sure atleast one of the values being divided is a double by adding a "d" to it or adding .0 to the value.

## Motion Magic Values
Motion Velocity and Accel Constraints to "smoothen" motion. Start lower and tune from there. Make use the logged values to make sure you are actually reaching the desired constraints before increasing them, you can have good values and a bad tune.

## Motor
Only used for sim, but easy to set so do it.

## Setpoints
Setpoints are kept in an enum so you can control the subsystem in plain english. Just add the setpoint values you use to the enum with proper naming.
