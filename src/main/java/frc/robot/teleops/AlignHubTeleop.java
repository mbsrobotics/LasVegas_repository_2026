package frc.robot.teleops;

import com.ctre.phoenix6.SignalLogger;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.DriveSubsystem;

public class AlignHubTeleop extends Command {
    private final DriveSubsystem swerve;
    public static final String m_cam_one = "limelight-one";

    // private final DriveSubsystem m_robotDrive = new DriveSubsystem();
    // Tuning constants
    private final double targetArea = 0.4;   // midpoint of your 0.3range
    private final double areaDeadband = 0.03; // avoid twitch
    private final double txDeadband = 3.0;

    private final double kP_area = 0.02;
    private final double kP_tx = 0.12;

    private final double maxSpeed = 3;
    private final double minForwardSpeed = 0.2; // small minimum speed
    private final double backSpeed = -0.3; // speed to back up when tag not visible

    private final double rightOffset = -15.0; // adjust to move right

    public AlignHubTeleop(DriveSubsystem swerve) {
        this.swerve = swerve;
        addRequirements(swerve);
    }

    /** Returns true if tag 10 is detected */
    private boolean hasTag10() {
        return LimelightHelpers.getTV(m_cam_one) 
               && (LimelightHelpers.getFiducialID(m_cam_one) == 10 || LimelightHelpers.getFiducialID(m_cam_one) == 26);
    }

    private boolean hasLeftTrench() {
        return LimelightHelpers.getTV(m_cam_one)
            && (LimelightHelpers.getFiducialID(m_cam_one) == 7 || LimelightHelpers.getFiducialID(m_cam_one) == 23);
    }

    private boolean hasRightTrench() {
        return LimelightHelpers.getTV(m_cam_one)
            && (LimelightHelpers.getFiducialID(m_cam_one) == 12 || LimelightHelpers.getFiducialID(m_cam_one) == 28);
    }

    @Override
    public void initialize() {
        swerve.drive(0, 0, 0, true); // stop wheels
    }

    @Override
    public void execute() {
        double ySpeed = 0;
        double xSpeed = 0;

        // --- Back up until tag 10 is detected ---

        // Strafing based on trench
        // if (hasLeftTrench()) {
        //     xSpeed = 0.5; // strafe right
        //     ySpeed = -0.5;
        // } else if (hasRightTrench()) {
        //     xSpeed = -0.5; // strafe left
        //     ySpeed = -0.5;
        // }

        if (hasLeftTrench()) {
            swerve.drive(-0.1, -0.3, 0, true);
            return;
        }

        else if (hasRightTrench()) {
            swerve.drive(-0.1, 0.3, 0, true);
            return;
        }

        else if (hasTag10()) {
            // Tag 10 detected, proceed with normal alignment
            double area = LimelightHelpers.getTA(m_cam_one);
            double tx = LimelightHelpers.getTX(m_cam_one);

            // --- Forward/backward ---
            double areaError = targetArea - area;
            if (Math.abs(areaError) >= areaDeadband) {
                ySpeed = areaError * kP_area;
                if (Math.abs(ySpeed) < minForwardSpeed) {
                    ySpeed = minForwardSpeed * Math.signum(ySpeed);
                }
                ySpeed = MathUtil.clamp(ySpeed, -maxSpeed, maxSpeed);
            }

            // --- Left/right ---
            double txError = -(tx - rightOffset);
            xSpeed = Math.abs(txError) < txDeadband ? 0 : txError * kP_tx;
            xSpeed = MathUtil.clamp(xSpeed, -maxSpeed, maxSpeed);

            swerve.drive(ySpeed, xSpeed, 0, true);
        }

        else if (!hasTag10()) {
            ySpeed = -0.5;
            swerve.drive(ySpeed, 0, 0, true);
            return;
        }
    }

    @Override
    public boolean isFinished() {
        double area = LimelightHelpers.getTA(m_cam_one);
        double tx = LimelightHelpers.getTX(m_cam_one);
        double txError = tx - rightOffset;

        boolean aligned = Math.abs(area - targetArea) < areaDeadband
                       && Math.abs(txError) < txDeadband;

        // finish if aligned or timeout reached
        return aligned;
    }

    @Override
    public void end(boolean interrupted) {
        swerve.drive(0, 0, 0, false);
    }
}

//package frc.robot.teleops;

// import java.time.Year;

// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj.Timer;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.LimelightHelpers;
// import frc.robot.subsystems.DriveSubsystem;

// public class AlignHubTeleop extends Command {
//     private final DriveSubsystem swerve;
//     public static final String m_cam_one = "limelight-one";

//     // private final DriveSubsystem m_robotDrive = new DriveSubsystem();
//     // Tuning constants
//     private final double targetArea = 0.4;   // midpoint of your 0.3range
//     private final double areaDeadband = 0.03; // avoid twitch
//     private final double txDeadband = 5;

//     private final double kP_area = 0.02;
//     private final double kP_tx = 0.12;

//     private final double maxSpeed = 3;
//     private final double minForwardSpeed = 0.2; // small minimum speed
//     private final double backSpeed = -0.3; // speed to back up when tag not visible

//     private final double rightOffset = -15.0; // adjust to move right

//     public AlignHubTeleop(DriveSubsystem swerve) {
//         this.swerve = swerve;
//         addRequirements(swerve);
//     }

//     /** Returns true if tag 10 is detected */
//     private boolean hasTag10() {
//         return LimelightHelpers.getTV(m_cam_one) 
//                && LimelightHelpers.getFiducialID(m_cam_one) == 10 || LimelightHelpers.getFiducialID(m_cam_one) == 26;
//     }

//     private boolean hasLeftTrench() {
//         return LimelightHelpers.getTV(m_cam_one)
//             && LimelightHelpers.getFiducialID(m_cam_one) == 7 || LimelightHelpers.getFiducialID(m_cam_one) == 23;
//     }

//     private boolean hasRightTrench() {
//         return LimelightHelpers.getTV(m_cam_one)
//             && LimelightHelpers.getFiducialID(m_cam_one) == 12 || LimelightHelpers.getFiducialID(m_cam_one) == 28;
//     }

//     @Override
//     public void initialize() {
//         swerve.drive(0, 0, 0, true); // stop wheels
//         swerve.zeroHeading();
//     }

//     @Override
// public void execute() {
//     double ySpeed = 0;
//     double xSpeed = 0;

//     // BACK UP UNTIL TAG 10
//     if (!hasTag10()) {
//         ySpeed = -0.5;
//         swerve.drive(ySpeed, 0, 0, true);
//         return;
//     }

//     if (hasLeftTrench()) {
//         xSpeed = 0.5;
//         ySpeed = -0.5;
//     } 
//     else if (hasRightTrench()) {
//         xSpeed = -0.5;
//         ySpeed = -0.5;
//     }

//     double area = LimelightHelpers.getTA(m_cam_one);
//     double tx = LimelightHelpers.getTX(m_cam_one);

//     double areaError = targetArea - area;
//     ySpeed = areaError * kP_area;

//     double txError = -(tx - rightOffset);
//     xSpeed = txError * kP_tx;

//     swerve.drive(ySpeed, xSpeed, 0, true);
// }

//     @Override
//     public boolean isFinished() {
//         double area = LimelightHelpers.getTA(m_cam_one);
//         double tx = LimelightHelpers.getTX(m_cam_one);
//         double txError = tx - rightOffset;

//         boolean aligned = Math.abs(area - targetArea) < areaDeadband
//                        && Math.abs(txError) < txDeadband;

//         // finish if aligned or timeout reached
//         return aligned;
//     }

//     @Override
//     public void end(boolean interrupted) {
//         swerve.drive(0, 0, 0, false);
//     }
// }