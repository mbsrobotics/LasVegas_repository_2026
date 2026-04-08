package frc.robot.autos;

import edu.wpi.first.wpilibj.Timer;
import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

public class OutOfWayAuto extends Command{
    // 1s = 46" from hub
    private final double duration = 1;
    private Timer timer = new Timer();
    private final DriveSubsystem swerve;
    
    public OutOfWayAuto(DriveSubsystem swerve) {
        this.swerve = swerve;

        addRequirements(swerve);
    }

    public void initialize() {
        timer.reset();
        timer.start();
    }

    public void execute() {
        swerve.drive(0, 0.3, 0, false);

    }

    public boolean isFinished() {
        return timer.hasElapsed(duration);
    }
}
