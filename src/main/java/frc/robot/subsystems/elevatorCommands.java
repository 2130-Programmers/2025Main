/*  package frc.robot.subsystems;

 

public class elevatorCommands extends elevator {

    private double targetPosition = 0;

    public void setTargetPosition(double position) {
        this.targetPosition = position;
    }

    private boolean movingToTarget = false;

    public void moveToTargetPosition() {

        double currentPos = lEncoderPos(); // Assuming you use left encoder for control
        double error = targetPosition - currentPos;
        

        if (!movingToTarget) {
            movingToTarget = true;
        }

        // Simple proportional control for demonstration
        double liftSpeed = 0.2; // Adjust based on your needs
        if (Math.abs(error) > 0.15 ) { // Small threshold for stopping
            if (error > 0) {
                lLiftySpark.set(liftSpeed);
                rLiftySpark.set(liftSpeed);
            } else {
                lLiftySpark.set(-liftSpeed);
                rLiftySpark.set(-liftSpeed);
            }
        } else {
            lLiftySpark.stopMotor();
            rLiftySpark.stopMotor();
            movingToTarget = false; // Reset moving state
        }
    }

   

    // Add your encoder position methods here...
}
  */