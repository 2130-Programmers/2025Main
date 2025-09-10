package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkMax;



public class HandClass extends SubsystemBase {

    
    
    public final SparkMax handOneSparkMax = new SparkMax(14, MotorType.kBrushed);
    public final SparkMax handTwoSparkMax = new SparkMax(12, MotorType.kBrushed);
    public final SparkMax handThreeSparkMax = new SparkMax(13, MotorType.kBrushed);
   
    
    double averageDraw = (handOneSparkMax.getOutputCurrent() + handTwoSparkMax.getOutputCurrent() + handThreeSparkMax.getOutputCurrent())/3;
   
public void intakeMotors(double speed){
    
    if(speed == 0){

    handOneSparkMax.stopMotor();
    handTwoSparkMax.stopMotor();
    handThreeSparkMax.stopMotor();
    } else{
        handOneSparkMax.set(speed);
        handTwoSparkMax.set(speed);
        handThreeSparkMax.set(speed);  
    }

   }
  

    public void intakeGamePiece(){

        final double STALL_CURRENT_THRESHOLD = 20.0; //  threshold (amps)

       
        if (averageDraw > STALL_CURRENT_THRESHOLD) {
            intakeMotors(0);
            } else{
            intakeMotors(.5);
            }

    }
}
