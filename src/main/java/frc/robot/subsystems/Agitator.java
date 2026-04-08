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

public class Agitator extends SubsystemBase{
   private final SparkMax agitator_Motor;
    boolean Inward = false;
    boolean Outward = false;

    public Agitator() {
        agitator_Motor = new SparkMax(24, MotorType.kBrushless);
    }

    public void RotateMotorInward(double speed) {
        if (Inward == false) {
            agitator_Motor.set(speed);
            Inward = true;
            Outward = false;
        }

        else if (Inward) {
            agitator_Motor.set(0.0);
            Inward = false;
            Outward = false;
        }
    }

    public void RotateMotorOutward(double speed) {
        if (Outward == false) {
            agitator_Motor.set(speed);
            Outward = true;
            Inward = false;
        }

        else if (Outward) {
            agitator_Motor.set(0.0);
            Outward = false;
            Inward = false;
        }
    }

    public void StopMotor(double speed) {
        agitator_Motor.set(0.0);

    }
}

// package frc.robot.subsystems;

// import com.revrobotics.spark.SparkMax;
// import com.revrobotics.spark.SparkBase.PersistMode;
// import com.revrobotics.spark.SparkLowLevel.MotorType;

// import edu.wpi.first.wpilibj2.command.SubsystemBase;

// import com.revrobotics.spark.SparkFlex;


// public class Agitator extends SubsystemBase{
//      private final SparkFlex agitator_Motor;
//      boolean Inward = false;
//      boolean Outward = false;

//      public Agitator() {  
//           agitator_Motor = new SparkFlex(24, MotorType.kBrushless);
//     }

//      public void spinPositive(Double speed) {
//           if (Inward == false) {
//                agitator_Motor.set(speed);
//                Inward = true;
//                Outward = false;
//           }

//           else if (Inward) {
//                agitator_Motor.set(0.0);
//                Inward = false;
//                Outward = false;
//           }
//      }

//      public void spinNegative(Double speed) {
//           agitator_Motor.set(speed);
//           if (Outward == false) {
//                agitator_Motor.set(speed);
//                Outward = true;
//                Inward = false;
//           }

//         else if (Outward) {
//                agitator_Motor.set(0.0);
//                Outward = false;
//                Inward = false;
//           }
//      }

//      public void stopMotor() {
//           agitator_Motor.set(0.0);
//      }
// }

