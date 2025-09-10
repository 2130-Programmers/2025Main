package frc.robot.subsystems;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.DigitalInput;



public class elevator  extends TimedRobot {
     public final SparkMax lLiftySpark = new SparkMax(10, MotorType.kBrushless);
    public final SparkMax rLiftySpark = new SparkMax(11, MotorType.kBrushless);

    
    public double leftZeroOffset = 0.0;

    public double rightZeroOffset = 0.0;


    private double getEncoderPosition(SparkMax motor) {
        try {
            return motor.getEncoder().getPosition();
        } catch (Exception e) {
            System.err.println("Error reading encoder position:" + e.getMessage());
            return 0; // Default value on error
        }
    }
  
    public double lEncoderPos() {
        return getEncoderPosition(lLiftySpark)- leftZeroOffset;
    }
    
    public double rEncoderPos() {
        return getEncoderPosition(rLiftySpark) - rightZeroOffset;
    }
    // Right elevator motor

    
    // PID constants
  /*   final double kP = 0.505;
    final double kI = 0.27;
    final double kD = .32; */
     final double kP = 0.485; 
    final double kI = 0.2;
    final double kD = .425;  
  /*   final double kP = 1; 
    final double kI = 0.04;
    final double kD = 1; */
    final double iLimit = 1;

    // Maximum speed percentage (0.0 to 1.0)
    final double maxSpeedPercentage = 0.1;

    // PID variables
    double errorSum = 0;
    double lastTimestamp = 0;
    double lastError = 0;

   
    
    public void lEncoderView(){
        System.out.println("Left:"+lEncoderPos()+"Right:"+ rEncoderPos());
    }

    @Override
    public void robotPeriodic() {
        // Display encoder positions
        SmartDashboard.putNumber("Left Elevator Pos", lEncoderPos());
        SmartDashboard.putNumber("Right Elevator Pos", rEncoderPos());
        
    }
    public double rightOutputSpeed;
    public double leftOutputSpeed;

  
    
    public void calculateSpeed(double setpoint) {
       

        // Get the desired setpoint (could be set via a method)
        // Fetching setpoint from a method

        // Get the current positions of the elevators
        


        // Calculate the errors for both elevators
        double leftError = setpoint - lEncoderPos();
        double rightError = setpoint - rEncoderPos();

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
         leftOutputSpeed = kP * leftError + kI * errorSum + kD * leftErrorRate;

        // PID calculations for right elevator
        double rightErrorRate = (rightError - lastError) / dt;
        rightOutputSpeed = kP * rightError + kI * errorSum + kD * rightErrorRate;

        // Apply speed limit
        leftOutputSpeed *= maxSpeedPercentage;
        rightOutputSpeed *= maxSpeedPercentage;
        
     
        // Ensure output speed is within motor limits
        leftOutputSpeed = Math.max(Math.min(leftOutputSpeed, .2), -.2); // Clamping to [-1.0, 1.0]
        rightOutputSpeed = Math.max(Math.min(rightOutputSpeed, .2), -.2); // Clamping to [-1.0, 1.0]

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



    
    private double targetPosition = 0;

    public void setTargetPosition(double position) {
        this.targetPosition = position;
    }
    
    public void encoderView() {
        System.out.print("Right Encoder Pos: "+ rEncoderPos() + "Left Encoder Pos:" + rEncoderPos());
    }
 
    public boolean timerStarted = false;
    public boolean loop;

    public void moveToTargetPosition() {

      
        
        loop = true;
        while (loop = true) {
            
            double currentPos = rEncoderPos(); // Assuming you use left encoder for control
            double error = targetPosition - currentPos;

        // Simple proportional control for demonstration
       
            
        
        if (Math.abs(error) > 2) { // Small threshold for stopping
            
                calculateSpeed(targetPosition);  
         
        } else {
            lLiftySpark.stopMotor();
            rLiftySpark.stopMotor();
            loop = false;
           return;
           
    }
        }
    }


    public DigitalInput leftDIO = new DigitalInput(9);
    
    public DigitalInput rightDIO = new DigitalInput(8);
    
    public boolean leftIsTriggered;
        
    
    public boolean rightIsTriggered;
 
    public boolean leftIsMoving;
    public boolean rightIsMoving;
    

    public void zeroElevator(){
        
        leftIsMoving = true;
        rightIsMoving = true;
        while(leftIsMoving == true || rightIsMoving == true){

        leftIsTriggered = leftDIO.get();
        rightIsTriggered = rightDIO.get();
        
        if (leftIsTriggered == true) {
            lLiftySpark.set(-0.2);
            
        } else {
            lLiftySpark.stopMotor();
            leftZeroOffset = getEncoderPosition(lLiftySpark);
           
            leftIsMoving = false;
        }
    
   
        if (rightIsTriggered == true) {
            rLiftySpark.set(-0.2);
        } else {
            rLiftySpark.stopMotor();
            rightZeroOffset = getEncoderPosition(rLiftySpark);
             
            rightIsMoving = false;
        }
    }
    }

       /* 
        if (rCurrentDraw > STALL_CURRENT_THRESHOLD) {

            rLiftySpark.stopMotor();
            rightZeroOffset = rEncoderPos();              
        } else {
            rLiftySpark.set(-.1);
        }
        */
    }
    





