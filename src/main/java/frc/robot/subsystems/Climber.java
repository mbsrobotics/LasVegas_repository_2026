package frc.robot.subsystems;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.AbsoluteEncoder;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.XboxController;

import frc.robot.Constants.OIConstants;

public class Climber extends SubsystemBase {

    private final SparkFlex climb_motor;
    private final AbsoluteEncoder pos;
    private final XboxController m_driverController = new XboxController(OIConstants.kDriverControllerPort);

    public double rotations = 0;
    private boolean hasCounted = false;
    private boolean top = false;
    private boolean bottom = true;
    public double speed;

    // NEW: track last commanded motor speed
    public double lastSetSpeed = 0;

    public Climber() {
        climb_motor = new SparkFlex(23, MotorType.kBrushless);
        pos = climb_motor.getAbsoluteEncoder();
    }

    // Track which direction climber is trying to move
    public void RotateClimber(double speed) {
        lastSetSpeed = speed;
        climb_motor.set(speed);


    }

    public void StopClimber(double speed) {
        lastSetSpeed = 0;
        climb_motor.set(0.0);
    }

    // Convert absolute encoder 0rotations degrees
    public double GetPosition() {
        return pos.getPosition() * 360.0;
    }

@Override
public void periodic() {

    double position = GetPosition();

    // WIDER ZONE for rotation counting (0degrees)
    boolean inZone = (position >= 100 && position <= 120);

    // --- FIXED ROTATION COUNTER ---
    if (inZone && !hasCounted) {

        if (lastSetSpeed > 0) {
            // going UP
            rotations += 1;
            top = false;
            bottom = false;
        } 
        else if (lastSetSpeed < 0) {
            // going DOWN
            rotations -= 1;
            top = false;
            bottom = false;
        }

        hasCounted = true;
        System.out.println("Rotations = " + rotations);
    }

    if (!inZone) {
        hasCounted = false;
    }


    // --- FIXED TOP STOP ---
    if (rotations >= 3 && lastSetSpeed > 0) {

        StopClimber(0.0);
        top = true;
        bottom = false;

        System.out.println("HIT TOP LIMIT STOPPED");
    }

    // --- FIXED BOTTOM STOP ---
    if (rotations <= 0 && lastSetSpeed < 0) {

        StopClimber(0.0);
        bottom = true;
        top = false;

        System.out.println("HIT BOTTOM LIMIT STOPPED");
    }

    SmartDashboard.putNumber("Encoder Rotation", position);
    SmartDashboard.putNumber("Climber Rotations", rotations);
}

    public void teleopInit() {
        // rotations = 0;
        // hasCounted = false;
        // top = false;
        // lastSetSpeed = 0;
    }
}