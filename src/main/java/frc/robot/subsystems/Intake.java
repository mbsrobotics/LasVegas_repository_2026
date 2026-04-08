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

public class Intake extends SubsystemBase{
   private final SparkMax intake_motor;
    boolean Inward = false;
    boolean Outward = false;

    public Intake() {
        intake_motor = new SparkMax(25, MotorType.kBrushless);
    }

    public void RotateMotorInward(double speed) {
        // if (Inward == false) {
            intake_motor.set(speed);
        //     Inward = true;
        //     Outward = false;
        // }

        // else if (Inward) {
        //     intake_motor.set(0.0);
        //     Inward = false;
        //     Outward = false;
        // }
    }

    public void RotateMotorOutward(double speed) {
        // if (Outward == false) {
            intake_motor.set(speed);
            // Outward = true;
            // Inward = false;
        // }

        // else if (Outward) {
            // intake_motor.set(0.0);
            // Outward = false;
            // Inward = false;
        // }
    }

    public void StopMotor(double speed) {
        intake_motor.set(0.0);

    }
}
