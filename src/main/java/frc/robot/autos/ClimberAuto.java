// package frc.robot.autos;

// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj.Timer;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.LimelightHelpers;
// import frc.robot.subsystems.DriveSubsystem;

// public class ClimberAuto extends Command {
//     private final DriveSubsystem swerve;
//     public static final String m_cam_one = "limelight-one";

//     // Tuning constants
//     private final double targetArea = 0.4;   // midpoint of your 0.3range
//     private final double areaDeadband = 0.03; // avoid twitch
//     private final double txDeadband = 3.0;

//     private final double kP_area = 0.02;
//     private final double kP_tx = 0.12;

//     private final double maxSpeed = 3;
//     private final double minForwardSpeed = 0.2; // small minimum speed
//     private final double backSpeed = -0.3; // speed to back up when tag not visible

//     private final double rightOffset = -15.0; // adjust to move right

//     private double txMin = -10;
//     private double txMax = 20;
//     private double targetTX = 0;

//     private double areaMin = 0;
//     private double areaMax = 0;
//     // double test = MathUtil.clamp(tx, -10, 20);

//     private Timer timer;
//     private final double duration; // max time to finish

//     public ClimberAuto(DriveSubsystem swerve, double duration) {
//         this.swerve = swerve;
//         this.duration = duration;
//         addRequirements(swerve);
//     }

//     /** Returns true if tag 10 is detected */
//     private boolean hasTag10() {
//         return LimelightHelpers.getTV(m_cam_one) 
//                && LimelightHelpers.getFiducialID(m_cam_one) == 10 || LimelightHelpers.getFiducialID(m_cam_one) == 26;
//     }

//     private boolean hasTrenchTag() {
//         return LimelightHelpers.getTV(m_cam_one)
//             && LimelightHelpers.getFiducialID(m_cam_one) == 12 || LimelightHelpers.getFiducialID(m_cam_one)  == 28;
//     }

//     private boolean TrenchAligned() {
//         double tx = LimelightHelpers.getTX(m_cam_one);
//         if (!hasTrenchTag()) return false;
//         // double area = LimelightHelpers.getTA(m_cam_one);
//         // double areaMax = LimelightHelpers.getTX(m_cam_one);
//         // LimelightHelpers.getTX(m_cam_one) <= -10
//         // && LimelightHelpers.getTX(m_cam_one) <= 20;
//         return tx >= txMin && tx <= txMax; // true if tx is within min/max range
//     }

//     @Override
//     public void initialize() {
//         swerve.drive(0, 0, 0, true); // stop wheels
//         timer.reset();
//         timer.start();
//     }

//     @Override
//     public void execute() {
//         double tx = LimelightHelpers.getTX(m_cam_one);

//         double xSpeed = 0;  // left/right
//         double ySpeed = 0;  // forward/back
//                 // Get current robot heading in degrees
//         double heading = swerve.getHeading(); // 0 = forward

//         // Calculate rotation command
//         double kP_rot = 0.1; // tuning constant for turning speed
//         double rotCommand = -heading * kP_rot; // negative because positive rotation turns clockwise

//         // Clamp rotation to avoid too fast spinning
//         rotCommand = MathUtil.clamp(rotCommand, -0.5, 0.5);

//         if (!hasTrenchTag()) {
//             xSpeed = 3;
//         }
        
//         else if (!TrenchAligned()) {
//             if (tx < txMin) {
//                 xSpeed = -2;
//             }
//             else if (tx > txMax) {
//                 xSpeed = 2;
//             }
//         }

//         else if (TrenchAligned()) {
//             ySpeed = -2;
//         }

//         swerve.drive(ySpeed, xSpeed, rotCommand, false);
//         // --- Back up until tag 10 is detected ---
//         // if (!hasTag10()) {
//         //     swerve.drive(backSpeed, 0, 0, true);
//         //     return;
//         // }

//         // // Tag 10 detected, proceed with normal alignment
//         // double area = LimelightHelpers.getTA(m_cam_one);
//         // double tx = LimelightHelpers.getTX(m_cam_one);

//         // // --- Forward/backward ---
//         // double areaError = targetArea - area;
//         // double ySpeed = 0;
//         // if (Math.abs(areaError) >= areaDeadband) {
//         //     ySpeed = areaError * kP_area;
//         //     if (Math.abs(ySpeed) < minForwardSpeed) {
//         //         ySpeed = minForwardSpeed * Math.signum(ySpeed);
//         //     }
//         //     ySpeed = MathUtil.clamp(ySpeed, -maxSpeed, maxSpeed);
//         // }

//         // // --- Left/right ---
//         // double txError = -(tx - rightOffset);
//         // double xSpeed = Math.abs(txError) < txDeadband ? 0 : txError * kP_tx;
//         // xSpeed = MathUtil.clamp(xSpeed, -maxSpeed, maxSpeed);

//         // swerve.drive(ySpeed, xSpeed, 0, true);
//     }

//     @Override
//     public boolean isFinished() {
//         // double area = LimelightHelpers.getTA(m_cam_one);
//         // double tx = LimelightHelpers.getTX(m_cam_one);
//         // double txError = tx - rightOffset;

//         // boolean aligned = Math.abs(area - targetArea) < areaDeadband
//         //                && Math.abs(txError) < txDeadband;

//         // boolean timedOut = Timer.getFPGATimestamp() - startTime >= timeoutSeconds;

//         // finish if aligned or timeout reached
//         // return aligned /*|| timedOut*/;
//         return timer.hasElapsed(duration);
//     }

//     @Override
//     public void end(boolean interrupted) {
//         swerve.drive(0, 0, 0, false);
//     }
// }