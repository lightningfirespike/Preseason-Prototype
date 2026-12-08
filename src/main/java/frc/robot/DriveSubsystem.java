package frc.robot;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;

public class DriveSubsystem extends SubsystemBase
{


    public static SparkMaxConfig DefaultConfig = new SparkMaxConfig();    

    static {
        DefaultConfig.smartCurrentLimit(50);
        DefaultConfig.idleMode(IdleMode.kCoast);
        DefaultConfig.openLoopRampRate(1.0);
        DefaultConfig.inverted(false);
        DefaultConfig.voltageCompensation(12);
    }
    private SparkMax Frontrightmotor;
    private SparkMax Frontleftmotor;
    private SparkMax Backrightmotor;
    private SparkMax Backleftmotor;
    public static final int kFrontrightID = 13;
    public static final int kFrontleftiD = 4;
    public static final int kBackRightID = 11;
    public static final int kBackLeftID = 3;
    private static final double kEpsilon = 0.05;   


    @SuppressWarnings("removal")
    public DriveSubsystem()
    {


    Frontrightmotor = new SparkMax(kFrontrightID, MotorType.kBrushless);
    Frontrightmotor.configure(DefaultConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    Frontleftmotor = new SparkMax(kFrontleftiD, MotorType.kBrushless);
    Frontleftmotor.configure(DefaultConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    Backleftmotor = new SparkMax(kBackLeftID, MotorType.kBrushless);
    Backleftmotor.configure(DefaultConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    Backrightmotor = new SparkMax(kBackRightID,MotorType.kBrushless);
    Backrightmotor.configure(DefaultConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
  
    }


      
    





void drive(double leftjoystickValue, double rightjoystickValue)
{
    //double averagejoystickvalue;
    //averagejoystickvalue = (leftjoystickValue+rightjoystickValue)/2;
    
      if (Math.abs(leftjoystickValue) > kEpsilon)
      {
        Frontleftmotor.set(-leftjoystickValue);
      }
      else
      {
        Frontleftmotor.stopMotor();
      }

      if (Math.abs(rightjoystickValue) > kEpsilon )
      {
        Frontrightmotor.set(rightjoystickValue);
      }
      else
      {
        Frontrightmotor.stopMotor();
      } 
    }
  }