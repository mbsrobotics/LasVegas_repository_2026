package frc.robot.autos;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.DriveSubsystem;

/**
 * AlignHubAuto
 * 
 * This command:
 * 1. Avoids trench AprilTags if seen
 * 2. Aligns to a target AprilTag (ID 10 or 26)
 * 3. Controls distance using target area (TA)
 * 4. Controls left/right alignment using tx
 * 5. Defaults to backing up if no target is found
 */
public class AlignHubAuto extends Command {

    // ---------------- SUBSYSTEM ----------------
    private final DriveSubsystem swerve;

    // Limelight name (must match your Limelight config)
    public static final String m_cam_one = "limelight-one";

    // ---------------- TUNING CONSTANTS ----------------

    // Desired target area (controls distance from tag)
    private final double minTargetArea = 0.4;
    private final double maxTargetArea = 0.7;

    private final double LeftMostX = -5;
    private final double RightMostX = -15;
    
    // Get Limelight values
    private final double tx = LimelightHelpers.getTX(m_cam_one); // horizontal offset

    // Acceptable error range for distance
    // private final double areaDeadband = 0.03;

    // Acceptable error range for horizontal alignment
    private final double txDeadband = 3.0;

    // Default backward speed when idle or aligned
    private final double backSpeed = -0.01;

    // Offset to aim slightly right of the tag (adjust for shooter position)
    private final double rightOffset = 0.0;

    double area = LimelightHelpers.getTA(m_cam_one); // target size (distance)

    public boolean yAlligned() {
        return area > minTargetArea && area < maxTargetArea;
    }
    
    public boolean xAlligned() {
        return tx < LeftMostX && tx > RightMostX;
    }

    // ---------------- CONSTRUCTOR ----------------
    public AlignHubAuto(DriveSubsystem swerve) {
        this.swerve = swerve;

        // Declare subsystem requirement
        addRequirements(swerve);
    }

    // ---------------- TAG DETECTION ----------------

    /**
     * Checks if the desired scoring tag is visible (ID 10 or 26)
     */
    private boolean hasTag10() {
        return LimelightHelpers.getTV(m_cam_one)
            && (LimelightHelpers.getFiducialID(m_cam_one) == 10
            || LimelightHelpers.getFiducialID(m_cam_one) == 26);
    }

    /**
     * Detects left trench tags (avoid these)
     */
    private boolean hasLeftTrench() {
        return LimelightHelpers.getTV(m_cam_one)
            && (LimelightHelpers.getFiducialID(m_cam_one) == 7
            ||  LimelightHelpers.getFiducialID(m_cam_one) == 23);
    }

    /**
     * Detects right trench tags (avoid these)
     */
    private boolean hasRightTrench() {
        return LimelightHelpers.getTV(m_cam_one)
            && (LimelightHelpers.getFiducialID(m_cam_one) == 12
            ||  LimelightHelpers.getFiducialID(m_cam_one) == 28);
    }

    // ---------------- COMMAND LIFECYCLE ----------------

    /**
     * Called once when the command starts
     */
    @Override
    public void initialize() {
        // Stop robot before starting
        swerve.drive(0, 0, 0, false );

        // Reset gyro for consistent field-relative driving
        swerve.zeroHeading();
    }

    /**
     * Runs every ~20ms while the command is active
     */
    @Override
    public void execute() {

        // Speeds for driving
        double ySpeed = 0; // forward/backward
        double xSpeed = 0; // left/right

        // ---------------- PRIORITY 1: AVOID TRENCH ----------------

        if (hasLeftTrench()) {
            // Move backward and left to escape left trench
            swerve.drive(-0.3, -0.3, 0, false );
            return;
        } 
        else if (hasRightTrench()) {
            // Move backward and right to escape right trench
            swerve.drive(-0.3, 0.3, 0, false);
            return;
        }

        // ---------------- PRIORITY 2: ALIGN TO TARGET ----------------

        if (hasTag10() && !yAlligned()) {

            // -------- DISTANCE CONTROL (FORWARD / BACKWARD) --------

            if (area < minTargetArea) {
                // Robot is too close → move back (less negative)
                ySpeed = -0.01;

            } 
            else if (area > maxTargetArea) {
                // Robot is too far → move forward faster
                ySpeed = 0.01;

            } 
            if (yAlligned()) {
                // Within acceptable range → keep slowly backing up
                ySpeed = 0;
            }
        }

            // -------- LEFT / RIGHT ALIGNMENT --------

            // Apply offset so robot aims slightly right of target
            double txError = tx;

            if (hasTag10() && yAlligned() && !xAlligned()) {

                if (tx > LeftMostX) {
                    // Target is too far left → move right
                    xSpeed = 0.01;

                }
                else if (tx < RightMostX) {
                    // Target is too far right → move left
                    xSpeed = -0.01;

                }

                if (xAlligned()) {
                    xSpeed = 0;
                }
            }

            else if (xAlligned()){
                xSpeed = 0;
            }

        if (!hasTag10()) {
            // ---------------- FALLBACK: NO TARGET ----------------

            // If no valid tag is seen, keep backing up straight
            swerve.drive(backSpeed, -0.2, 0, false);

        }

        // Drive using calculated speeds
        swerve.drive(ySpeed, xSpeed, 0, false);
        return;
    }

    /**
     * Determines when the command is finished
     */
    @Override
    public boolean isFinished() {

        // Get current vision data
        double area = LimelightHelpers.getTA(m_cam_one);
        double tx   = LimelightHelpers.getTX(m_cam_one);

        // Apply offset to alignment
        double txError = tx - rightOffset;

        // Finish when:
        // - distance is correct
        // - horizontal alignment is correct
        return yAlligned()
            && Math.abs(txError) < txDeadband;
    }

    /**
     * Called when command ends or is interrupted
     */
    @Override
    public void end(boolean interrupted) {
        // Stop robot movement
        swerve.drive(0, 0, 0, false);
    }
}

// package frc.robot.autos;

// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.LimelightHelpers;
// import frc.robot.subsystems.DriveSubsystem;

// // Command that automatically aligns the robot to an AprilTag
// // while continuing to drive backwards
// public class AlignHubAuto extends Command {

//     // Reference to your swerve drivetrain
//     private final DriveSubsystem swerve;

//     // Name of the Limelight camera (must match your Limelight config)
//     public static final String m_cam_one = "limelight-one";

//     // ---------------- TUNING CONSTANTS ----------------

//     // Desired target size (TA = target area) → controls distance from tag
//     private final double targetArea = 0.4;

//     // Deadband so robot doesn't twitch when close enough
//     private final double areaDeadband = 0.03;

//     // Deadband for horizontal alignment (tx)
//     private final double txDeadband = 3.0;

//     // Proportional gain for forward/backward movement
//     private final double kP_area = 0.02;

//     // Proportional gain for left/right alignment
//     private final double kP_tx = 0.12;

//     // Maximum allowed speed (safety clamp)
//     private final double maxSpeed = 3;

//     // Minimum speed so robot doesn't stall when correcting
//     private final double minForwardSpeed = 0.2;

//     // Constant backward speed when no target OR forcing reverse
//     private final double backSpeed = -0.4;

//     // Offset to intentionally aim slightly right of the tag
//     // (useful depending on shooter position)
//     private final double rightOffset = -15.0;

//     // Constructor: receives drivetrain and declares requirement
//     public AlignHubAuto(DriveSubsystem swerve) {
//         this.swerve = swerve;
//         addRequirements(swerve);
//     }

//     /** 
//      * Checks if Limelight sees a valid AprilTag (ID 10 or 26)
//      * getTV() = "target valid"
//      */
//     private boolean hasTag10() {
//         return LimelightHelpers.getTV(m_cam_one) 
//             && (LimelightHelpers.getFiducialID(m_cam_one) == 10 
//             || LimelightHelpers.getFiducialID(m_cam_one) == 26);
//     }

//     /** Detects left trench tags */
//     private boolean hasLeftTrench() {
//         return LimelightHelpers.getTV(m_cam_one)
//             && (LimelightHelpers.getFiducialID(m_cam_one) == 7 
//             || LimelightHelpers.getFiducialID(m_cam_one) == 23);
//     }

//     /** Detects right trench tags */
//     private boolean hasRightTrench() {
//         return LimelightHelpers.getTV(m_cam_one)
//             && (LimelightHelpers.getFiducialID(m_cam_one) == 12 
//             || LimelightHelpers.getFiducialID(m_cam_one) == 28);
//     }

//     // Called once when command starts
//     @Override
//     public void initialize() {
//         // Stop robot before starting
//         swerve.drive(0, 0, 0, true);

//         // Reset gyro heading so field-relative driving is consistent
//         swerve.zeroHeading();
//     }

//     // Runs every scheduler loop (~20ms)
//     @Override
//     public void execute() {

//         // Initialize speeds
//         double ySpeed = 0; // forward/backward
//         double xSpeed = 0; // left/right

//         // ---------------- PRIORITY 1: AVOID TRENCH ----------------
//         // If trench tags are seen, override everything and move away

//         if (hasLeftTrench()) {
//             // Move backward + left to avoid left trench
//             swerve.drive(-0.3, -0.3, 0, true);
//             return; // skip rest of logic
//         }

//         if (hasRightTrench()) {
//             // Move backward + right to avoid right trench
//             swerve.drive(-0.3, 0.3, 0, true);
//             return; // skip rest of logic
//         }

//         // ---------------- PRIORITY 2: ALIGN TO TARGET ----------------
//         if (hasTag10()) {

//             // Get Limelight measurements
//             double area = LimelightHelpers.getTA(m_cam_one); // size of target
//             double tx = LimelightHelpers.getTX(m_cam_one);   // horizontal offset

//             // -------- DISTANCE CONTROL (forward/backward) --------
//             double areaError = targetArea - area;

//             // Only move if outside deadband
//             if (Math.abs(areaError) > areaDeadband) {

//                 // Proportional control
//                 ySpeed = areaError * kP_area;

//                 // Prevent extremely slow movement
//                 if (Math.abs(ySpeed) < minForwardSpeed) {
//                     ySpeed = minForwardSpeed * Math.signum(ySpeed);
//                 }

//                 // Clamp to safe speeds
//                 ySpeed = MathUtil.clamp(ySpeed, -maxSpeed, maxSpeed);
//             }

//             // Force robot to always keep backing up slightly
//             // prevents stopping or creeping forward
//             ySpeed = Math.min(ySpeed, backSpeed);

//             // -------- LEFT/RIGHT ALIGNMENT --------
//             double txError = tx - rightOffset;

//             if (Math.abs(txError) > txDeadband) {
//                 // Proportional strafe correction
//                 xSpeed = -txError * kP_tx;

//                 // Clamp to safe speeds
//                 xSpeed = MathUtil.clamp(xSpeed, -maxSpeed, maxSpeed);
//             } else {
//                 // Within tolerance → stop strafing
//                 xSpeed = 0;
//             }

//             // Drive with calculated speeds
//             swerve.drive(ySpeed, xSpeed, 0, true);
//             return;
//         }

//         // ---------------- FALLBACK: NO TARGET ----------------
//         // If no tag is visible, just keep backing up straight
//         swerve.drive(backSpeed, 0, 0, true);
//     }

//     // Determines when command is "done"
//     @Override
//     public boolean isFinished() {

//         // Get current vision values
//         double area = LimelightHelpers.getTA(m_cam_one);
//         double tx = LimelightHelpers.getTX(m_cam_one);
//         double txError = tx - rightOffset;

//         // Command finishes when:
//         // - correct distance (area)
//         // - correct horizontal alignment (tx)
//         return Math.abs(area - targetArea) < areaDeadband
//             && Math.abs(txError) < txDeadband;
//     }

//     // Called when command ends or is interrupted
//     @Override
//     public void end(boolean interrupted) {

//         // Stop the robot
//         swerve.drive(0, 0, 0, false);
//     }
// }