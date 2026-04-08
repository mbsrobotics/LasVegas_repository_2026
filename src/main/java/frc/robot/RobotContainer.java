// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.trajectory.Trajectory;
import edu.wpi.first.math.trajectory.TrajectoryConfig;
import edu.wpi.first.math.trajectory.TrajectoryGenerator;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.PS4Controller.Button;
import frc.robot.Constants.AutoConstants;
import frc.robot.Constants.DriveConstants;
import frc.robot.Constants.OIConstants;
import frc.robot.autos.AlignHubAuto;
import frc.robot.autos.BackupAuto;
import frc.robot.autos.PickupAuto;
import frc.robot.autos.ReturnAuto;
import frc.robot.autos.ShooterAuto;
// import frc.robot.autos.startingLine;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.DriveSubsystem;
// import frc.robot.subsystems.TestElevator;
import frc.robot.subsystems.Agitator;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Shooter;
import frc.robot.LimelightHelpers;
import pabeles.concurrency.ConcurrencyOps.Reset;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.ConditionalCommand;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.Subsystem;
import edu.wpi.first.wpilibj2.command.SwerveControllerCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;
//import frc.robot.DriveToTarget;
// import frc.robot.testalign;

import java.time.Instant;
import java.util.List;

import org.ejml.equation.Macro.Assign;

import com.pathplanner.lib.commands.PathPlannerAuto;
import com.revrobotics.spark.SparkMax;
import com.ctre.phoenix6.hardware.Pigeon2;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.teleops.AlignHubTeleop;

/*
 * This class is where the bulk of the robot should be declared.  Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls).  Instead, the structure of the robot
 * (including subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {


  // The robot's subsystems
  private final DriveSubsystem m_robotDrive = new DriveSubsystem();
  // private final testalign hub = new testalign(m_robotDrive, testalign.camOne, 0, 1);
  private final Shooter shooter = new Shooter();
  private final Intake intake = new Intake();
  // private final TestElevator test = new TestElevator();
  private final LimelightHelpers m_cams = new LimelightHelpers();
  private final Climber climber = new Climber();
  private final Agitator agitator = new Agitator();
  private final ShooterAuto shooterauto = new ShooterAuto(shooter, agitator, intake, "limelight-one", 10, m_robotDrive);
  private boolean turnedOn = false;

  // The driver's controller
  XboxController m_driverController = new XboxController(OIConstants.kDriverControllerPort);

  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */

   //public MotorEncoder getMotorEncoder() {
    //return motorEncoder;
  //}


  public RobotContainer() {

    // Configure the button bindings
    configureButtonBindings();

    // Configure default commands
    m_robotDrive.setDefaultCommand(
        // The left stick controls translation of the robot.
        // Turning is controlled by the X axis of the right stick.
        new RunCommand(
            () -> m_robotDrive.drive(
                -MathUtil.applyDeadband(m_driverController.getLeftY(), OIConstants.kDriveDeadband),
                -MathUtil.applyDeadband(m_driverController.getLeftX(), OIConstants.kDriveDeadband),
                -MathUtil.applyDeadband(m_driverController.getRightX(), OIConstants.kDriveDeadband),
                true),
            m_robotDrive));
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be
   * created by
   * instantiating a {@link edu.wpi.first.wpilibj.GenericHID} or one of its
   * subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then calling
   * passing it to a
   * {@link JoystickButton}.
   */

public Command TeleopAutoShoot() {
  return new SequentialCommandGroup(
    new BackupAuto(m_robotDrive)
    // new AlignHubTeleop(m_robotDrive),
    // new ShooterAuto(shooter, agitator, intake, "limelight-one", 20.0, m_robotDrive)
    // new PickupAuto(m_robotDrive, 0),
    // new ReturnAuto(m_robotDrive),
    // new AlignHubAuto(m_robotDrive)
  );
}

  private void configureButtonBindings() {

    // new POVButton(m_driverController, 180)
    //     .whileTrue(new RunCommand(
    //         () -> m_robotDrive.setX(),
    //         m_robotDrive));

    //Keybind to reset Gyro by calling method zeroHeading from DriveSubsystem
    //uses the right bumber
    new POVButton(m_driverController, 180)
         .whileTrue(new RunCommand(() -> m_robotDrive.zeroHeading()));
    
    //makes robot perform ExampleAuto path made from pathplanner when
    //button A is pressed on controller
    // new JoystickButton(m_driverController, XboxController.Button.kA.value)
    // .onTrue(new PathPlannerAuto("ExampleAuto"));

    // new JoystickButton(m_driverController, XboxController.Button.kX.value)
    // .whileTrue(new RunCommand(
    //   () -> hub.RobotCircle(),
    //   m_robotDrive));

    //rotates the robot in a circle if no april tag detected, stops moving
    //if detects tag
    // new JoystickButton(m_driverController, XboxController.Button.kB.value)
    // .whileTrue(new AlignHub(m_robotDrive, AlignHub.camOne, 0, 1));

    //uses the camera one to drive closer to april tag and sets speed robot travels at
    // new JoystickButton(m_driverController, XboxController.Button.kB.value)
    // .whileTrue(new DriveToTarget(m_robotDrive, Constants.m_cam_two, 3, 1));

    //conditional command to allow parameters for buttons
    //commands.none() to do nothing if parameters not met
    // new JoystickButton(m_driverController, XboxController.Button.kY.value)
    // .onTrue(new ConditionalCommand(
    //   new PathPlannerAuto("ExampleAuto"),
    //   Commands.none(),
    //    DriveToTarget::isLimelightAligned));

    //rotates motor inward to bring in balls
    new JoystickButton(m_driverController, Button.kL1.value)
    .whileTrue(new InstantCommand(
      () -> intake.RotateMotorOutward(-1),
      intake))
    .whileFalse(new InstantCommand(
      () -> intake.StopMotor(0.0),
      intake));
    

    //rotates motor outward to push balls out
    new JoystickButton(m_driverController, Button.kR1.value)
    .whileTrue(new InstantCommand(
      () -> intake.RotateMotorInward(1),
      intake))
    .whileFalse(new InstantCommand(
      () -> intake.StopMotor(0.0),
      intake));



    // new Trigger(() -> m_driverController.getLeftBumperButton())
    // .whileTrue(new InstantCommand(
    //   () -> climber.LowerClimber(-0.1),
    // climber));

    // new POVButton(m_driverController, 90)
    // .whileTrue(new InstantCommand(
    //   () -> climber.RotateClimber(0.3),
    // climber))
    // .onFalse(new InstantCommand(
    //   () -> climber.StopClimber(0.0),
    // climber));

    //rotates climber up using button A. change speed in the brackets of LowerClimber
    new JoystickButton(m_driverController, XboxController.Button.kA.value)
    .whileTrue(new InstantCommand(
      () -> climber.RotateClimber(0.5),
      climber))
    .onFalse(new InstantCommand(
      () -> climber.StopClimber(0.0),
      climber));

      
    new JoystickButton(m_driverController, XboxController.Button.kY.value)
    .whileTrue(new InstantCommand(
      () -> climber.RotateClimber(-0.5),
    climber))
    .onFalse(new InstantCommand(
    () -> climber.StopClimber(0.0),
    climber));

    new JoystickButton(m_driverController, XboxController.Button.kX.value)
    .toggleOnTrue(TeleopAutoShoot());//new SequentialCommandGroup( 
  //     new AlignHubAuto(m_robotDrive), 
  //     new ShooterAuto(shooter, agitator, intake) 
  //  ));
          //turns on motor when button held down past 0.2 and stops motor when
          //button is released
          // new Trigger(() -> m_driverController.getRightTriggerAxis() > 0.2 )
          // .whileTrue(new InstantCommand(
          //   () -> shooter.ShootMotor(-0.65),
          //   shooter))
          // .onFalse(new InstantCommand(
          //   () -> shooter.StopMotor(0.0),
          //   shooter));
      
          //turns on motor when button held down to 0.9 and brings speed
          //back down if the button is held less than 0.9
    new Trigger(() -> m_driverController.getRightTriggerAxis() > 0.2)
    .whileTrue(new InstantCommand(
      () -> shooter.ShootMotor(-0.5),
      shooter))
    .onFalse(new InstantCommand(
      () -> shooter.StopMotor(0.0),
      shooter));

    new Trigger(() -> m_driverController.getLeftTriggerAxis() > 0.2)
    .whileTrue(new InstantCommand(
      () -> shooter.ShootMotor(0.9),
      shooter))
    .onFalse(new InstantCommand(
      () -> shooter.StopMotor(0.0),
      shooter));

    //turns the agitator depending on how much the trigger is pressed
    new POVButton(m_driverController, 270)
    .onTrue(new InstantCommand(
      () -> agitator.RotateMotorInward(0.3),
      agitator));
          new POVButton(m_driverController, 90)
    .onTrue(new InstantCommand(
      () -> agitator.RotateMotorOutward(-0.5),
      agitator));
          // .onFalse(new InstantCommand(
          //   () -> agitator.stopMotor(),
          //   agitator));
      
          // new Trigger(() -> m_driverController.getLeftTriggerAxis() > 0.9 )
          // .onTrue(new InstantCommand(
          //   () -> agitator.spinPositive(0.15),
          //   agitator));
          // .onFalse(new InstantCommand(
          //   () -> agitator.stopMotor(),
          //   agitator));
          
        }
      
        /**ass.
   *
   * @return the command to run in autonomous
   */
public Command getAutonomousCommand() {
    return new SequentialCommandGroup(
        new AlignHubTeleop(m_robotDrive),
        new ShooterAuto(shooter, agitator, intake, "limelight-one", 4.0, m_robotDrive),
        new PickupAuto(m_robotDrive, 6.0),
        new ReturnAuto(m_robotDrive),
        new AlignHubAuto(m_robotDrive),
        new ShooterAuto(shooter, agitator, intake, "limelight-one", 10, m_robotDrive)
        // new PickupAuto(m_robotDrive, 8.0)
    );
    // ).withTimeout(3.0); //amount of time auto can run for
  }

  // public Command getAutonomousCommand() {
  //   return new startingLine(m_robotDrive);
  // }

   

      // // Create config for trajectory
    // TrajectoryConfig config = new TrajectoryConfig(
    //     AutoConstants.kMaxSpeedMetersPerSecond,
    //     AutoConstants.kMaxAccelerationMetersPerSecondSquared)
    //     // Add kinematics to ensure max speed is actually obeyed
    //     .setKinematics(DriveConstants.kDriveKinematics);

    // // An example trajectory to follow. All units in meters.
    // Trajectory exampleTrajectory = TrajectoryGenerator.generateTrajectory(
    //     // Start at the origin facing the +X direction
    //     new Pose2d(0, 0, new Rotation2d(0)),
    //     // Pass through these two interior waypoints, making an 's' curve path
    //     List.of(new Translation2d(1, 1), new Translation2d(2, -1)),
    //     // End 3 meters straight ahead of where we started, facing forward
    //     new Pose2d(3, 0, new Rotation2d(0)),
    //     config);

    // var thetaController = new ProfiledPIDController(
    //     AutoConstants.kPThetaController, 0, 0, AutoConstants.kThetaControllerConstraints);
    // thetaController.enableContinuousInput(-Math.PI, Math.PI);

    // SwerveControllerCommand swerveControllerCommand = new SwerveControllerCommand(
    //     exampleTrajectory,
    //     m_robotDrive::getPose, // Functional interface to feed supplier
    //     DriveConstants.kDriveKinematics,

    //     // Position controllers
    //     new PIDController(AutoConstants.kPXController, 0, 0),
    //     new PIDController(AutoConstants.kPYController, 0, 0),
    //     thetaController,
    //     m_robotDrive::setModuleStates,
    //     m_robotDrive);

    // // Reset odometry to the starting pose of the trajectory.
    // m_robotDrive.resetOdometry(exampleTrajectory.getInitialPose());

    // // Run path following command, then stop at the end.
    // return swerveControllerCommand.andThen(() -> m_robotDrive.drive(0, 0, 0, false));
}
