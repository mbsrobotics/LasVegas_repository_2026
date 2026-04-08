// package frc.robot.subsystems;

// import com.revrobotics.spark.SparkMax;
// import com.revrobotics.spark.SparkBase.PersistMode;
// import com.revrobotics.spark.SparkLowLevel.MotorType;
// import com.revrobotics.spark.config.SparkMaxConfig;
// //import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
// import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.servohub.ServoHub.ResetMode;
// import com.revrobotics.spark.SparkAbsoluteEncoder;

// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import com.revrobotics.spark.SparkClosedLoopController;
// import com.revrobotics.spark.SparkFlex;
// import com.revrobotics.RelativeEncoder;
// import frc.robot.Constants.DriveConstants;
// import frc.robot.subsystems.MAXSwerveModule;
// import com.revrobotics.AbsoluteEncoder;
// import com.revrobotics.spark.SparkFlexExternalEncoder;
// import com.revrobotics.REVLibError;

// import com.revrobotics.RelativeEncoder;


// public class TestElevator extends SubsystemBase {

//     private SparkMax m_motor;
//     private RelativeEncoder m_encoder;
//     // //dont actually have a spark max might need fixing later
//     // private final SparkFlex m_motor;
//     // //can be used if youre using sparkflex
//     // //private SparkFlex flex = new SparkFlex(40, MotorType.kBrushless);
//     // private final AbsoluteEncoder m_absEncoder;
//     // private SparkMaxConfig config = new SparkMaxConfig();
//     // private double targetPosition = 0.0;
//     // private final RelativeEncoder m_relEncoder;
//     // //private boolean encoderInitialized = false;
//     // private double simulatedDegrees = 0.0;
//     // private static final double GEAR_RATIO = 3.0;

//     // public testEncoder() {
//     //     m_motor = new SparkFlex(35, MotorType.kBrushless);
//     //     // Initialize hardware safely here
//     //     m_absEncoder = m_motor.getAbsoluteEncoder();
//     //     m_relEncoder = m_motor.getEncoder();

//     //     m_motor.set(0.05);
//     //     m_relEncoder.setPosition(180.0);
//     //     /*config
//     //         .inverted(true)*/
//     //         //use IdleMode.kCoast if you want the motor to rotate to the position and then be able to rotate with force afterwards
//     //         //otherwise if you want it to lock in the position after rotation then use IdleMode.kBrake
//     //         //.idleMode(IdleMode.kBrake);
//     //     /*config.encoder
//     //         .positionConversionFactor(1.0 / GEAR_RATIO)
//     //         .velocityConversionFactor(1.0 / GEAR_RATIO);*/
//     //     /*config.closedLoop
//     //         .feedbackSensor(FeedbackSensor.kPrimaryEncoder)*/
//     //         //adjust p to adjust speed of rotation
//     //         //   |
//     //         //  \ /
//     //         /* .pid(0.05, 0.0, 0);
//     //     m_motor.configure(config, SparkMax.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
//     //     /*double absRot = m_absEncoder.getPosition();
//     //     if (absRot > 0.5) {
//     //         absRot -= 1.0;
//     //     }
//     //     targetPosition = absRot;*/
//     //     /*double absRot = m_absEncoder.getPosition();
//     //     if (absRot > 0.5) {
//     //         absRot -= 1.0;
//     //     }

//     //     m_relEncoder.setPosition(0.0);*/

//     // }

//     // public void rotateByDegrees(double degrees) {
//     //     // Convert absolute degrees to rotations
//     //     /*double rotationsToAdd = degrees / 360.0;
//     //     targetPosition += rotationsToAdd;
//     //     m_motor.getClosedLoopController()
//     //         .setReference(targetPosition, SparkMax.ControlType.kPosition);*/

//     //     double currentPosition = m_absEncoder.getPosition();
//     //     targetPosition = currentPosition + (degrees / 360.0);
//     //     m_motor.getClosedLoopController()
//     //         .setReference(currentPosition, SparkFlex.ControlType.kPosition);
//     // }
    

//     // //percentage
//     // public double getRotationPercentage() {
//     //     return m_absEncoder.getPosition() * 100;
//     // }

//     // //degrees
//     // public double getRotationDegrees() {
//     //     return m_absEncoder.getPosition() * 360;
//     // }

//     // //rotations per second
//     // public double getRotationVelocity() {
//     //     return m_absEncoder.getVelocity() * 360;
//     // }

//     // public double getRelativeDegrees() {
//     //     return m_absEncoder.getPosition() * 360;
//     // }

//     // @Override
//     // public void periodic() {
//     //     SmartDashboard.putNumber("Rotation Percentage", getRotationPercentage());
//     //     SmartDashboard.putNumber("Rotation Degrees", getRotationDegrees());
//     //     SmartDashboard.putNumber("Rotation Velocity", getRotationVelocity());
//     //     SmartDashboard.putNumber("Target Position (rotations)", targetPosition);
//     //     SmartDashboard.putNumber("Relative Degrees", getRelativeDegrees());
//     // }

//     public TestElevator() {
//         //m_motor = new SparkMax(23, MotorType.kBrushless);

//         //m_motor.

//         m_encoder = m_motor.getEncoder();
//         }

//     public void execute() {
//         if (m_encoder.getPosition() > 20) {
//             m_motor.set(0.3);
//         }
//     }

//     public void encoder() {
//         m_encoder.getPosition();
//     }


// }

