
package frc.robot;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import com.revrobotics.RelativeEncoder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
//test
public class ArmElevationSubsystem extends SubsystemBase
{
    private SparkMax Linactuatormotor;
    public static int kLiftID = 12;
    private static final double kEpsilon = 0.05;
//declare motor types
    public ArmElevationSubsystem()
    {
    Linactuatormotor = new SparkMax(kLiftID, MotorType.kBrushless);
    }


    //function to move the lift

    void lift(double lefttriggervalue, double righttriggervalue) 
    {
        if ((righttriggervalue)>kEpsilon)
        {
            Linactuatormotor.set(-righttriggervalue);
        }
        else if((lefttriggervalue)>kEpsilon)
        {
            Linactuatormotor.set(lefttriggervalue);
        }
        else 
        {
            Linactuatormotor.stopMotor();
        }
    }
}