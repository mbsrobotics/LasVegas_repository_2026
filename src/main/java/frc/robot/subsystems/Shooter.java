package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.servohub.ServoHub.ResetMode;
import com.revrobotics.spark.SparkAbsoluteEncoder;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.RelativeEncoder;

import frc.robot.Configs;
import frc.robot.Constants.DriveConstants;

import javax.lang.model.util.ElementScanner6;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkFlexExternalEncoder;
import com.revrobotics.REVLibError;


public class Shooter extends SubsystemBase{
    private final SparkFlex shooter_Motor;

    public Shooter() {
        shooter_Motor = new SparkFlex(22, MotorType.kBrushless);
    }

    public void ShootMotor(double speed) {
        shooter_Motor.set(speed);
    }

    public void StopMotor(double speed) {
        shooter_Motor.set(speed);
    }
}
