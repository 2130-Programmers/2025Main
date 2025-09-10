/* package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkLowLevel.MotorType;


public class LiftyDrive {
    private final SparkMax lLiftySpark;
    private final SparkMax rLiftySpark;

    public final RelativeEncoder lLiftyEncoder;
    public final RelativeEncoder rLiftyEncoder;


    public LiftyDrive(int lLiftyCANId, int rLiftyCANId){
        lLiftySpark = new SparkMax(lLiftyCANId, MotorType.kBrushless);
        rLiftySpark = new SparkMax(rLiftyCANId, MotorType.kBrushless);

        lLiftyEncoder = lLiftySpark.getEncoder();
        rLiftyEncoder = rLiftySpark.getEncoder();
    }

} */

//no idea what i'm doing rn, refer to other commant/button binding sections in other bots. '25 swerve code is not a usefull learning tool.
/* 
public class LiftyDrive {
    private final SparkMax lLiftySpark;
    private final SparkMax rLiftySpark;

    private final RelativeEncoder lLiftyEncoder;
    private final RelativeEncoder rLiftyEncoder;

   // private final PIDController pidController;
    
    // Tuning constants for PID controller
    private final double kP = 0.1; 
    private final double kI = 0.0; 
    private final double kD = 0.0;

    public LiftyDrive(int lLiftyCANId, int rLiftyCANId) {
        // Initialize motors
        lLiftySpark = new SparkMax(lLiftyCANId, MotorType.kBrushless);
        rLiftySpark = new SparkMax(rLiftyCANId, MotorType.kBrushless);

        // Initialize encoders
        lLiftyEncoder = lLiftySpark.getEncoder();
        rLiftyEncoder = rLiftySpark.getEncoder();

        // Initialize the PID controller with tuning constants
       // pidController = new PIDController(kP, kI, kD);
    }

    // Method to synchronize motors based on encoder values
    public void syncMotors() {
        // Get the encoder positions for both motors
        double lPosition = lLiftyEncoder.getPosition();
        double rPosition = rLiftyEncoder.getPosition();

        // Calculate the position error (difference between left and right motor encoders)
        double positionError = lPosition - rPosition;

        // Get the PID output based on the position error
        //double pidOutput = pidController.calculate(positionError);

        // Adjust the motor speeds to keep them in sync
       // double lMotorSpeed = lLiftySpark.get() + pidOutput;
        //double rMotorSpeed = rLiftySpark.get() - pidOutput;

        // Apply the corrected speeds to the motors
       // lLiftySpark.set(lMotorSpeed);
       // rLiftySpark.set(rMotorSpeed);
    }

    // Method to set the motor speed directly (if needed)
    public void setMotorSpeed(double speed) {
        lLiftySpark.set(speed);
        rLiftySpark.set(speed);
    }
}
 */