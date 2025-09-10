package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class WristSubsystem extends SubsystemBase {

    
    
  
        public final SparkMax lSpinySpark = new SparkMax(15, MotorType.kBrushless);
        public final SparkMax rSpinySpark = new SparkMax(16, MotorType.kBrushless);
    
        private double targetPosition = 0;
    
        // PID constants
        private final double kP = 0.5;
        private final double kI = 0.01;
        private final double kD = 0.1;
        private final double iLimit = 1.0;
    
        // PID variables
        private double errorSum = 0;
        private double lastError = 0;
        private double lastTimestamp = 0;
    

     /*    //Make Encoder method
           uuuuuuuuuuuuuuuuuuuu
          u" uuuuuuuuuuuuuuuuuu "u
        u" u$$$$$$$$$$$$$$$$$$$$u "u
      u" u$$$$$$$$$$$$$$$$$$$$$$$$u "u
    u" u$$$$$$$$$$$$$$$$$$$$$$$$$$$$u "u
  u" u$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$u "u
u" u$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$u "u
$ $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ $
$ $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ $
$ $$$" ... "$...  ...$" ... "$$$  ... "$$$ $
$ $$$u `"$$$$$$$  $$$  $$$$$  $$  $$$  $$$ $
$ $$$$$$uu "$$$$  $$$  $$$$$  $$  """ u$$$ $
$ $$$""$$$  $$$$  $$$u "$$$" u$$  $$$$$$$$ $
$ $$$$....,$$$$$..$$$$$....,$$$$..$$$$$$$$ $
$ $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ $
"u "$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$" u"
  "u "$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$" u"
    "u "$$$$$$$$$$$$$$$$$$$$$$$$$$$$" u"
      "u "$$$$$$$$$$$$$$$$$$$$$$$$" u"
        "u "$$$$$$$$$$$$$$$$$$$$" u"
          "u """""""""""""""""" u"
            """""""""""""""""""" */
        
    
        public double wristEncoderPos() {
            return 0.0;
        }
           
    
        public void setTargetPosition(double position) {
            this.targetPosition = position;
        }
    
        public void moveToTargetPosition() {
            double currentPos = wristEncoderPos();
            double error = targetPosition - currentPos;
    
            // Get current time
            double currentTimestamp = Timer.getFPGATimestamp();
            double dt = currentTimestamp - lastTimestamp;
    
            // PID calculations
            errorSum += error * dt;
            if (errorSum > iLimit) {
                errorSum = iLimit;
            } else if (errorSum < -iLimit) {
                errorSum = -iLimit;
            }
    
            double derivative = (error - lastError) / dt;
            double output = (kP * error) + (kI * errorSum) + (kD * derivative);
    
            // Clamp output to the range [-1.0, 1.0]
            output = Math.max(Math.min(output, 1.0), -1.0);
    
            // Set motor speeds
            if (Math.abs(error) > 0.15) { // Small threshold for stopping
                lSpinySpark.set(output);
                rSpinySpark.set(output); // Assuming symmetrical control
            } else {
                lSpinySpark.stopMotor();
                rSpinySpark.stopMotor();
                // Reset PID values when at the target
                errorSum = 0;
                lastError = 0;
            }
    
            // Update last values for next iteration
            lastTimestamp = currentTimestamp;
            lastError = error;
        }
        
        
    
    
}
