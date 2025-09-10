/*package frc.robot.subsystems;

import java.rmi.registry.RegistryHandler;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.sim.SparkRelativeEncoderSim;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkRelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.util.sendable.Sendable;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;
import frc.robot.subsystems.LiftyDrive;

import edu.wpi.first.wpilibj.TimedRobot;


import edu.wpi.first.wpilibj.Timer;

public class UpDownMachine extends SubsystemBase {

    public static final String upDownDrive = null;
    private final SparkMax lLiftySpark = new SparkMax(10, MotorType.kBrushless);
    private final SparkMax rLiftySpark = new SparkMax(11, MotorType.kBrushless);

    private final double lLiftSpeedEx = 0.1;
    private final double rLiftSpeedEx = 0.1; 
     private double adjustedLSpeed;
    private double adjustedRSpeed; 
    
            
        
    
    method to set elevator speed
     * @param lLiftSpeed        Left hand elevator speed
     * @param rLiftSpeed        Right hand elevator speed
     
         public void alignLift(double adjustedLSpeed, double adjustedRSpeed){
    
             while (rEncoderPos(rLiftySpark) - .075 > lEncoderPos(lLiftySpark) && lEncoderPos(lLiftySpark) > .075 + rEncoderPos(rLiftySpark) ) {
                 if (rEncoderPos(rLiftySpark) > lEncoderPos(lLiftySpark)) {
              adjustedLSpeed = lLiftSpeed;
              adjustedRSpeed = rLiftSpeed + 0.1;
    
            }
                 else if(rEncoderPos(rLiftySpark) < lEncoderPos(lLiftySpark)) {
              adjustedLSpeed = lLiftSpeed + 0.1;
              adjustedRSpeed = rLiftSpeed;
            }
        } 
                
    
        }
     
    public void upDownDrive(double lLiftSpeed, double rLiftSpeed){
    
        
            while (rEncoderPos(rLiftySpark) > lEncoderPos(lLiftySpark)) {
                rLiftySpark.set(lLiftSpeed);
                lLiftySpark.set(rLiftSpeed + 1);

            }
            while(rEncoderPos(rLiftySpark) < lEncoderPos(lLiftySpark)) {
                rLiftySpark.set(rLiftSpeed + .1);
                lLiftySpark.set(lLiftSpeed);
            } 
        lLiftySpark.set(lLiftSpeed);
        rLiftySpark.set(lLiftSpeed); 
    }  *//* 
    public void upDownDrive(double liftSpeed) {
       

        // Move both motors at the same speed
        while (true) {
            // Get the current encoder positions
         

            // If the motors are in sync, continue at the same speed
            if (Math.abs(lEncoderPos(lLiftySpark) - rEncoderPos(rLiftySpark)) < 0.05) {  // Small threshold to allow for minor variations
                lLiftySpark.set(liftSpeed);  // Set both motors to move
                rLiftySpark.set(liftSpeed);
            } else {
                // If one motor is ahead or behind, adjust the other motor's speed to sync up
                if (lEncoderPos(lLiftySpark) > rEncoderPos(rLiftySpark)) {
                    rLiftySpark.set(liftSpeed);  // Slow down right motor to catch up
                    lLiftySpark.set(liftSpeed-.05);  // Keep left motor moving
                } else if (rEncoderPos(rLiftySpark) > lEncoderPos(lLiftySpark)) {
                    lLiftySpark.set(liftSpeed);  // Slow down left motor to catch up
                    rLiftySpark.set(liftSpeed-.05);  // Keep right motor moving
                }
            }

            // Optional: Add a small delay to prevent excessive CPU usage (e.g., 20 ms)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Exit condition (you can add an additional condition to break out of the loop if needed)
            // For example, stop after a certain amount of time or distance.
        }
    }  */
    /*     public final void alignLift(double adjustedLSpeed, double adjustedRSpeed){

            while (rEncoderPos(rLiftySpark) - .075 > lEncoderPos(lLiftySpark) && lEncoderPos(lLiftySpark) > .075 + rEncoderPos(rLiftySpark) ) {
                if (rEncoderPos(rLiftySpark) > lEncoderPos(lLiftySpark)) {
             adjustedLSpeed = lLiftSpeedEx;
             adjustedRSpeed = rLiftSpeedEx + 0.1;
   
           }
                else if(rEncoderPos(rLiftySpark) < lEncoderPos(lLiftySpark)) {
             adjustedLSpeed = lLiftSpeedEx + 0.1;
             adjustedRSpeed = rLiftSpeedEx;
           }
        }
    } 
           

    
       
    
        
       lLiftySpark.set(adjustedLSpeed);
        rLiftySpark.set(adjustedRSpeed);
    }

    public void stopLift(){
        lLiftySpark.stopMotor();
        rLiftySpark.stopMotor();
    }
    public double lEncoderPos(SparkMax lLiftySpark2){
            return lLiftySpark.getEncoder().getPosition();
    }
    public double rEncoderPos(SparkMax rLiftySpark2){
        return rLiftySpark.getEncoder().getPosition();
}
   // public void lEncoderView(){
        //System.out.println(lEncoderPos(lLiftySpark), rEncoderPos(rLiftySpark));
    //}
    public void rEncoderView(){
        System.out.println("Right Encoder:"+ rEncoderPos(rLiftySpark));
        
        System.out.println("Left Encoder:"+ lEncoderPos(lLiftySpark));
    }
    
}
//no idea what i'm doing rn, refer to other command/button binding sections in other bots. '25 swerve code is not a usefull learning tool.



public void upDownDrive(){
   

    // PID constants
    final double kP = 0.5;
    final double kI = 0.5;
    final double kD = 0.1;
    final double iLimit = 1;

    // Maximum speed percentage (0.0 to 1.0)
    final double maxSpeedPercentage = 0.5; // 50%

    // PID variables
    double errorSum = 0;
    double lastTimestamp = 0;
    double lastError = 0;


    @Override
    public void robotPeriodic() {
        // Display encoder positions
        SmartDashboard.putNumber("Left Elevator Pos", lEncoderPos(lLiftySpark));
        SmartDashboard.putNumber("Right Elevator Pos", rEncoderPos(rLiftySpark));
    }

    @Override
    public void teleopPeriodic() {
        // Get the desired setpoint (could be set via a method)
        double setpoint = getSetpoint(); // Fetching setpoint from a method

        // Get the current positions of the elevators
        double leftPos = lEncoderPos(lLiftySpark);
        double rightPos = rEncoderPos(rLiftySpark);

        // Calculate the errors for both elevators
        double leftError = setpoint - leftPos;
        double rightError = setpoint - rightPos;

        // Get current time
        double currentTimestamp = Timer.getFPGATimestamp();
        double dt = currentTimestamp - lastTimestamp;

        // PID calculations for left elevator
        errorSum += leftError * dt;
        if (errorSum > iLimit) {
            errorSum = iLimit;
        } else if (errorSum < -iLimit) {
            errorSum = -iLimit;
        }

        double leftErrorRate = (leftError - lastError) / dt;
        double leftOutputSpeed = kP * leftError + kI * errorSum + kD * leftErrorRate;

        // PID calculations for right elevator
        double rightErrorRate = (rightError - lastError) / dt;
        double rightOutputSpeed = kP * rightError + kI * errorSum + kD * rightErrorRate;

        // Apply speed limit
        leftOutputSpeed *= maxSpeedPercentage;
        rightOutputSpeed *= maxSpeedPercentage;

        // Ensure output speed is within motor limits
        leftOutputSpeed = Math.max(Math.min(leftOutputSpeed, 1.0), -1.0); // Clamping to [-1.0, 1.0]
        rightOutputSpeed = Math.max(Math.min(rightOutputSpeed, 1.0), -1.0); // Clamping to [-1.0, 1.0]

        // Output to motors
        lLiftySpark.set(leftOutputSpeed);
        rLiftySpark.set(rightOutputSpeed);

        // Update last values
        lastTimestamp = currentTimestamp;
        lastError = leftError; // Store lastError for left elevator
    }

    // Method to set the desired setpoint
    public void setElevatorSetpoint(double newSetpoint) {
        // Update the setpoint (you can store it if needed)
    }

    // Method to get the current setpoint (for simplicity)
    private double getSetpoint() {
        // Return the current setpoint. You can modify this to pull from a stored value.
        return 0; // Placeholder; replace with actual setpoint retrieval
    }

    private double lEncoderPos(Spark motor) {
        // Implement this to return the left elevator encoder position
        return 0; // Placeholder
    }

    private double rEncoderPos(Spark motor) {
        // Implement this to return the right elevator encoder position
        return 0; // Placeholder
    }

}
*/
