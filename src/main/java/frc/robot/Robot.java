// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.PS5Controller;

import javax.xml.crypto.dsig.keyinfo.RetrievalMethod;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
@SuppressWarnings("removal")
public class Robot extends TimedRobot {
  private DriveSubsystem driveSubsystem = new DriveSubsystem();
  private ArmElevationSubsystem ArmElevationSubsystem = new ArmElevationSubsystem();
  private XboxController controller;
  public static SparkMaxConfig DefaultConfig = new SparkMaxConfig(); 
  static {
    DefaultConfig.smartCurrentLimit(50);
    DefaultConfig.idleMode(IdleMode.kCoast);
    DefaultConfig.openLoopRampRate(1.0);
    DefaultConfig.inverted(false);
  }

  public Robot() {}

  @Override
  public void robotInit() {
    controller = new XboxController(0);
  }

  @Override
  public void robotPeriodic() {}

  @Override
  public void autonomousInit() {}

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {}

  @Override
  public void teleopPeriodic() {
    driveSubsystem.drive(controller.getLeftY()*0.3,controller.getRightY()*0.3);
    ArmElevationSubsystem.lift(controller.getLeftTriggerAxis(), controller.getRightTriggerAxis());
  }
  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void testInit() {}

  @Override
  public void testPeriodic() {}

}


