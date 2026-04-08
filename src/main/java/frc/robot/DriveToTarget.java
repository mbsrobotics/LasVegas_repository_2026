// package frc.robot;

// import edu.wpi.first.math.geometry.Pose2d;
// import edu.wpi.first.math.geometry.Translation2d;
// import edu.wpi.first.math.kinematics.ChassisSpeeds;
// import frc.robot.subsystems.DriveSubsystem;
// import frc.robot.LimelightHelpers;
// import edu.wpi.first.wpilibj2.command.Command;

// public class DriveToTarget extends Command {

//     private final DriveSubsystem m_robotDrive;
//     private final double targetDistanceMeters;
//     private final double maxSpeed;

//     private static final double kP_LINEAR = 1.0;
//     private static final double kP_STRAFE = 1.0;
//     private static final double kP_ROT = 2.0;

//     public DriveToTarget(DriveSubsystem swerve, String mCamName, double targetDistanceMeters, double SpeedMetersPerSecond) {
//         this.m_robotDrive = swerve;
//         this.targetDistanceMeters = targetDistanceMeters;
//         this.maxSpeed = SpeedMetersPerSecond;

//         addRequirements(swerve);
//     }

//     //created for conditional command in robotcontainer to creatxe new button. when april tag is detected, do this path/auto
//     public static boolean isLimelightAligned() {
//         return (LimelightHelpers.getTX(Constants.m_cam_two) >= -10.0) &&
//                (LimelightHelpers.getTX(Constants.m_cam_two) <= 10.0) &&
//                (LimelightHelpers.getTA(Constants.m_cam_two) < 1.0) &&
//                (LimelightHelpers.getTV(Constants.m_cam_two) == true);
//     }
    

//     @Override
//     public void execute() {
//         if ((LimelightHelpers.getTX(Constants.m_cam_two) >= -10.0) && (LimelightHelpers.getTX(Constants.m_cam_two) <= 10.0) && (LimelightHelpers.getTA(Constants.m_cam_two) < 1.0) && (LimelightHelpers.getTV(Constants.m_cam_two) == true)) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(1, 0, 0));
//             return;
//         }

//         if ((LimelightHelpers.getTX(Constants.m_cam_two) <= -20.0) && (LimelightHelpers.getTA(Constants.m_cam_two) > 1.0) && (LimelightHelpers.getTV(Constants.m_cam_two) == true)) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(1, 1, 0));
//             return;
//         }

//         if ((LimelightHelpers.getTX(Constants.m_cam_two) >= 20.0) && (LimelightHelpers.getTA(Constants.m_cam_two) > 1.0) && (LimelightHelpers.getTV(Constants.m_cam_two) == true)) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(1, -1, 0));
//             return;
//         }

//         if (LimelightHelpers.getTV(Constants.m_cam_two) == false) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(0, 0, 0));
//             return;
//         }

//         if (LimelightHelpers.getTA(Constants.m_cam_two) > 1.0) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(0, 0, 0));
//             return;
//         }

//         var poseEstimate = LimelightHelpers.getBotPoseEstimate_wpiBlue(Constants.m_cam_two);
//         if (poseEstimate == null) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(0, 0, 0));
//             return;
//         }

//         Pose2d robotPose = poseEstimate.pose;
//         Translation2d translation = robotPose.getTranslation();

//         double distanceX = translation.getX() + targetDistanceMeters;
//         double distanceY = translation.getY();

//         if (Math.abs(distanceX) < 0.05 && Math.abs(distanceY) < 0.05) {
//             m_robotDrive.driveRobotRelative(new ChassisSpeeds(0, 0, 0));
//             return;
//         }

//         double forward = clamp(distanceX * kP_LINEAR, -maxSpeed, maxSpeed);
//         double strafe  = clamp(distanceY * kP_STRAFE, -maxSpeed, maxSpeed);
//         double rotation = clamp(-robotPose.getRotation().getRadians() * kP_ROT, -0.5, 0.5);

//         m_robotDrive.driveRobotRelative(new ChassisSpeeds(forward, strafe, rotation));
//     }

//     @Override
//     public void end(boolean interrupted) {
//         m_robotDrive.driveRobotRelative(new ChassisSpeeds(0, 0, 0));
//     }

//     private double clamp(double value, double min, double max) {
//         return Math.max(min, Math.min(max, value));
//     }
// }
