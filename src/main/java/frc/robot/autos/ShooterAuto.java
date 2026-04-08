package frc.robot.autos;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.Agitator;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.Intake;

public class ShooterAuto extends Command {
    private final DriveSubsystem drive;
    private final Shooter shooter;
    private final Agitator agitator;
    private final Intake intake;
    private final String camName;
    private final Timer timer = new Timer();
    private double duration; // seconds
    
    
        public ShooterAuto(Shooter shooter, Agitator agitator, Intake intake,
                           String camName, double duration, DriveSubsystem drive) {
            this.shooter = shooter;
            this.agitator = agitator;
            this.intake = intake;
            this.camName = camName;
            this.duration = duration;
            this.drive = drive;
        addRequirements(shooter, agitator, intake, drive);
    }

    public void RotateLeft() {

    }

    @Override
    public void execute() {
        drive.drive(0, 0, 0, false);
        // double tx = LimelightHelpers.getTX(camName);
        // if (Math.abs(tx - targetTx) < txDeadband) {
            // Only shoot if aligned
        shooter.ShootMotor(-0.5);
        agitator.RotateMotorInward(0.3);
        intake.RotateMotorInward(1.0);
        // } else {
            // shooter.StopMotor(0);
            // agitator.stopMotor();
            // intake.StopMotor(0);
        // }
    }

    @Override
    public void initialize() {
        timer.reset();
        timer.start();
    }


    @Override
    public void end(boolean interrupted) {
        shooter.StopMotor(0);
        agitator.StopMotor(0);
        intake.StopMotor(0);
    }

    @Override
    public boolean isFinished() {
        return timer.hasElapsed(duration); // finish after 3 seconds
    }
}