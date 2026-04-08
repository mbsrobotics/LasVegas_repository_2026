// //DONT TOUCH NEEDS WORK
// // -Richard-

// package frc.robot;

// import static edu.wpi.first.units.Units.Rotation;

// import com.fasterxml.jackson.annotation.JsonIgnore;

// import edu.wpi.first.math.geometry.Pose2d;
// import edu.wpi.first.math.geometry.Rotation2d;
// import edu.wpi.first.math.geometry.Translation2d;
// import edu.wpi.first.math.kinematics.ChassisSpeeds;
// import edu.wpi.first.math.kinematics.SwerveModuleState;
// import frc.robot.Constants.DriveConstants;
// import frc.robot.subsystems.DriveSubsystem;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.subsystems.MAXSwerveModule;
// import pabeles.concurrency.IntOperatorTask.Max;
// import frc.robot.subsystems.MAXSwerveModule;

// public class testalign extends Command{
//     private final DriveSubsystem m_robotDrive;
//     private final double DistanceFromTag;
//     private final double MaxSpeed;
//     private final String mainCam;
//     public boolean setXOn = false;
//     private MAXSwerveModule MaxSwerve;
//     //public boolean FoundTag;
//     public boolean TagAlligned = false;
    
//     //cameras
//     public static final String camOne = "limelight-one";
//     public static final String camTwo = "limelight-two";
//     public static final String camThree = "limelight-three";
//     public static final String camFour = "limelight-four";
//     public static final String camFive = "limelight-five";
    
//     public testalign(DriveSubsystem swerve, String Cam, double targetDistanceMeters, double SpeedMetersPerSecond) {
//         this.DistanceFromTag = targetDistanceMeters;
//         this.MaxSpeed = SpeedMetersPerSecond;
//         this.mainCam = Cam;
//         this.m_robotDrive = swerve;

//         addRequirements(swerve);

//     }

//     @Override
//     public void execute() {
//         RobotAlligned(mainCam);
//         if (TagAlligned /*&& FoundTag*/ == true) {
//             //StopRotation();
//             MoveForward();
//             //m_robotDrive.driveRobotRelative(new ChassisSpeeds(0, 0, 0));
            
//         }

//         else {
//             RobotCircle();
//         }
//     }

//     // @Override
//     // public boolean isFinished() {
//     //     return false;
//     // }

//     // @Override
//     // public void end(boolean interrupted) {
//     //     StopRotation();
//     // }

//     public void RobotCircle() {
//         //m_robotDrive.m_frontLeft.setDesiredState(new SwerveModuleState(0, Rotation2d.fromDegrees(-45)));
//         double RotationSpeed = MaxSpeed * DriveConstants.kMaxAngularSpeed;
//         m_robotDrive.drive(0.0, 0.0, RotationSpeed, false);
//     }

//     public void StopRotation() {
//         m_robotDrive.drive(0.0, 0.0, 0.0, false);
//     }

//     public boolean SearchForTag(String mainCam) {
//         return LimelightHelpers.getTV(mainCam);
//     }

//     public double ReadTag(String mainCam) {
//         return LimelightHelpers.getTX(mainCam);
//     }

//     // public static boolean GreaterThan10(String camOne) {
//     //     return FoundTag(camOne) == false && LimelightHelpers.getTX(camOne) >= -10.0
//     //     == true;
//     //}

//     public void MoveForward() {
//         m_robotDrive.drive(-1.0, 0, 0, false);
//     }

//     public void RobotAlligned(String mainCam) {
//         //boolean aligned = ReadTag() < 3.0;
//         // if (SearchForTag(mainCam)) {
//         //     //return;
//         //     FoundTag = true;
//         // }
//         // else {
//         //     FoundTag = false;
//         // }
//         if (SearchForTag(mainCam) == true && ReadTag(mainCam) <= 3.0 && ReadTag(mainCam) >= -3.0) {
//             TagAlligned = true;
//         }
//         else {
//             TagAlligned = false;
//         }
//     }

// }