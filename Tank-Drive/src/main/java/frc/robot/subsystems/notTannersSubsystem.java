// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkFlex;


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.revrobotics.spark.SparkLowLevel.MotorType;

public class notTannersSubsystem extends SubsystemBase {
  private final SparkFlex notTannersMotor;
  
  public static boolean intake;
  public static boolean outake;

  /** Creates a new notTannersSubsystem. */

  private SparkFlexConfig notTannerSparkConfig;
   
 
  public notTannersSubsystem() {
    notTannersMotor = new SparkFlex(Constants.notTannerConstants.INTAKE_CAN_ID, MotorType.kBrushless);
    notTannerSparkConfig = new SparkFlexConfig();

    notTannerSparkConfig.inverted(false);
    notTannerSparkConfig.idleMode(IdleMode.kBrake);
    notTannerSparkConfig.openLoopRampRate(0.25);

    notTannersMotor.configure(
    notTannerSparkConfig,
    ResetMode.kResetSafeParameters,
    PersistMode.kPersistParameters
    );

    intake = false;
    outake = false;
  }
  public void motorIn(){
    intake = true;
  }

  public void motorStop(){
    intake = false;
    outake = false;
  }

  public void motorOut(){
    outake = true;
  }
  
  public Command getMotorStop(){
    return this.runOnce(() -> { motorStop();});

  }

  public Command getMotorInCommand(){
  return this.runOnce(() -> { motorIn();});
  }

  public Command getMotorOutCommand(){
  return this.runOnce(() -> { motorOut();});
  }

  
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    if (intake == true){
      notTannersMotor.set(0.15);
      System.out.println("hello i am working & not tanner");

    }
    if (outake == true){
      notTannersMotor.set(-0.15);

    }

    if (!intake && !outake){
      notTannersMotor.set(0.0);
    }

  }
}
