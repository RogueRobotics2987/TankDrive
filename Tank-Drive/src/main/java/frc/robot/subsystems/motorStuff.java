// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants;

import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class motorStuff extends SubsystemBase {

  
  private final SparkMax oneMotor = new SparkMax(Constants.motorStuffClass.motorStuffCanID, MotorType.kBrushless);

  public void setForward() {
  oneMotor.set(0.5);
  }
  
  public void setBackward() {
    oneMotor.set(-0.5);
  }

  public void stop() {
    oneMotor.set(0.0);
  }

  /** Creates a new motorStuff. */
  public motorStuff() {
  
  }
  public Command getForwardCommand(){
    return this.runOnce(() -> { setForward();});
  }

  public Command getBackwardCommand(){
    return this.runOnce(() -> { setBackward();});
  }

   public Command getStopCommand(){
    return this.runOnce(() -> { stop();});
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
