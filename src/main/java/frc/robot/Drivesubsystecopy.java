/* 
package frc.robot;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;

public class DriveSubsystem extends SubsystemBase
{
    public static SparkMaxConfig DefaultConfig = new SparkMaxConfig();    
    private SparkMax Frontrightmotor;
    private SparkMax Frontleftmotor;
    private SparkMax Backrightmotor;
    private SparkMax Backleftmotor;
    public static final int kFrontrightID = 13;
    public static final int kFrontleftiD = 4;
    public static final int kBackRightID = 11;
    public static final int kBackLeftID = 3;
    private static final double kEpsilon = 0.05;   
    public DriveSubsystem()
    {
    Frontrightmotor = new SparkMax(kFrontrightID, MotorType.kBrushless);
    Frontleftmotor = new SparkMax(kFrontleftiD, MotorType.kBrushless);
    Backrightmotor = new SparkMax(kBackLeftID, MotorType.kBrushless);
    Backleftmotor = new SparkMax(kBackRightID, MotorType.kBrushless);
    }
      
    





void drive(double leftjoystickValue, double rightjoystickValue) {
    double averagejoystickvalue;
    averagejoystickvalue = (leftjoystickValue+rightjoystickValue)/2;
    
    //if (Math.abs(averagejoystickvalue)>kEpsilon)
    //{
      if (Math.abs(leftjoystickValue) > kEpsilon)
      {
        Frontleftmotor.set(-leftjoystickValue);
        Backleftmotor.set(leftjoystickValue);
      }
      /*else
      { 
        Frontleftmotor.stopMotor(); 
       Backleftmotor.stopMotor();
      }

      else if (Math.abs(rightjoystickValue) > kEpsilon )
      {
        Frontrightmotor.set(rightjoystickValue);
        Backrightmotor.set(rightjoystickValue);
      }
      //else 
      /*{
        Frontrightmotor.stopMotor(); 
        Backrightmotor.stopMotor();
      }
      
       //if (Math.abs(rightjoystickValue-leftjoystickValue) < kEpsilon )
      //{
        //Frontrightmotor.set(averagejoystickvalue);
        //Frontleftmotor.set(averagejoystickvalue);
        //Backrightmotor.set(averagejoystickvalue);
         //Backleftmotor.set(averagejoystickvalue);
      //} 
      else
      {
        //Frontleftmotor.stopMotor();
        //Frontrightmotor.stopMotor();
        //Backrightmotor.stopMotor();
        //Backleftmotor.stopMotor();
      } 
    }
  }
}
*/