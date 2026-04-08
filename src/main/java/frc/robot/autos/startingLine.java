// package frc.robot.autos;

// import frc.robot.subsystems.DriveSubsystem;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.LimelightHelpers;


// public class startingLine extends Command {
//     private final DriveSubsystem swerve;
//     public static final String m_cam_one = "limelight-one";

//     // desired distance away from target
//     private final double desiredDistance = 0.5;   //number tbd

//     //the tolerance or allowed error the robot can have
//     private final double tolerance = 0.05;

//     //the rate of speed 
//     private final double speedVar = 1.8;

//     private final double maxAutoSpeed = 7.0;

//     public startingLine(DriveSubsystem swerve) {
//         this.swerve = swerve;
//         addRequirements(swerve); //takes away drive access 
//     }
        
//     private boolean hasTag() {
//         return LimelightHelpers.getTV(m_cam_one)
//             && LimelightHelpers.getFiducialID(m_cam_one) == 12; //tag filter
//     }

//     //adds peridocail 
//     @Override
//     public void execute() { //runs code under button/autonomous conditions

//         if (!hasTag()) {
//             swerve.drive(0, 0, 0, false);
//             return;
//         }
        
//         //finds distance from tag 12
//         double distance = LimelightHelpers.getTA(m_cam_one);
//         double tx = LimelightHelpers.getTX(m_cam_one);

//         double distanceError = desiredDistance - distance;
//         double ySpeed = Math.abs(distanceError) < tolerance ? 0 
//                        : distanceError * speedVar;

//         double txError = -tx;  // negative because LL TX is reversed for strafe
//         double xSpeed = Math.abs(tx) < tolerance ? 0 
//                        : txError * 0.05;

//         ySpeed = Math.max(-maxAutoSpeed, Math.min(maxAutoSpeed, ySpeed));
//         xSpeed = Math.max(-maxAutoSpeed, Math.min(maxAutoSpeed, xSpeed));


//         swerve.drive(ySpeed, xSpeed, 0, true);
//     }

//     @Override
//     public boolean isFinished() {
//         if (!hasTag()) return false;
//         double distance = LimelightHelpers.getTA(m_cam_one);
//         double tx = LimelightHelpers.getTX(m_cam_one);

//         return Math.abs(distance - desiredDistance) < tolerance
//             && Math.abs(tx) < tolerance;
//     }

//     @Override
//     public void end(boolean interrupted) {
//         swerve.drive(0, 0, 0, false);
//     }
// }
