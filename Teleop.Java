/*
Copyright 2026 FIRST Tech Challenge Team FTC

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
*/
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * This file contains a minimal example of a Linear "OpMode". An OpMode is a 'program' that runs
 * in either the autonomous or the TeleOp period of an FTC match. The names of OpModes appear on
 * the menu of the FTC Driver Station. When an selection is made from the menu, the corresponding
 * OpMode class is instantiated on the Robot Controller and executed.
 *
 * Remove the @Disabled annotation on the next line or two (if present) to add this OpMode to the
 * Driver Station OpMode list, or add a @Disabled annotation to prevent this OpMode from being
 * added to the Driver Station.
 */
@TeleOp
public class File101 extends LinearOpMode {
    
    DcMotor frontLeft = null;
    DcMotor frontRight = null;
    DcMotor backLeft = null;
    DcMotor backRight = null;


    @Override
    public void runOpMode() {
        
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        
        
        
        

        telemetry.addData("Status", "Initialized");
        telemetry.update();
        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            telemetry.addData("Status", "Running");
            telemetry.update();
            
            while (opModeIsActive()) {
/*
    // Move forward for 1 second
   frontLeft.setPower(0.3);
    frontRight.setPower(0.3);
  backLeft.setPower(-0.3);
   backRight.setPower(0.3);
   sleep(1000);

    // Move backward for 1 second
    frontLeft.setPower(-0.3);
   frontRight.setPower(-0.3);
   backLeft.setPower(0.3);
    backRight.setPower(-0.3);
  sleep(1000);

     //stop
    frontLeft.setPower(0);
    frontRight.setPower(0);
   backLeft.setPower(0);
    backRight.setPower(0);
   
   
   //straif left
   frontLeft.setPower(-0.5);
    frontRight.setPower(0.5);
    backLeft.setPower(-0.5);
    backRight.setPower(-0.5);
    sleep(1000);
    //forward
    frontLeft.setPower(0.5);
    frontRight.setPower(0.5);
  backLeft.setPower(-0.5);
   backRight.setPower(0.5);
   sleep(1000);
    
    
    
    //Straif Right
    frontLeft.setPower(0.5);
    frontRight.setPower(-0.5);
    backLeft.setPower(0.5);
    backRight.setPower(0.5);
    sleep(1000);
    //backward
    frontLeft.setPower(-0.5);
   frontRight.setPower(-0.5);
   backLeft.setPower(0.5);
    backRight.setPower(-0.5);
  sleep(1000); 
  
  //R-Left
  frontLeft.setPower(-0.5);
   frontRight.setPower(0.5);
   backLeft.setPower(0.5);
   backRight.setPower(0.5);
   sleep(1000);
   
   //R-Right
   frontLeft.setPower(0.5);
   frontRight.setPower(-0.5);
   backLeft.setPower(-0.5);
   backRight.setPower(-0.5);
   sleep(1000);
   
   
   
    
    
    
    
    
    frontLeft.setPower(0);
   frontRight.setPower(0);
   backLeft.setPower(0);
   backRight.setPower(0);
   */
   
   
   
   if (gamepad1.left_stick_x > 0) {
    frontLeft.setPower(0.5);
   frontRight.setPower(-0.5);
   backLeft.setPower(-0.5);
   backRight.setPower(-0.5);
    
   } else if (-gamepad1.left_stick_x > 0) {
    frontLeft.setPower(-0.5);
   frontRight.setPower(0.5);
   backLeft.setPower(0.5);
   backRight.setPower(0.5);
   
   
    
   
   } else if (gamepad1.left_stick_y > 0) {
    frontLeft.setPower(0.5);
    frontRight.setPower(0.5);
  backLeft.setPower(-0.5);
   backRight.setPower(0.5);
   
   } else if (-gamepad1.left_stick_y > 0) {
    frontLeft.setPower(-0.5);
   frontRight.setPower(-0.5);
   backLeft.setPower(0.5);
    backRight.setPower(-0.5);
   
   } else if (gamepad1.right_stick_x > 0) {
    frontLeft.setPower(0.5);
    frontRight.setPower(-0.5);
    backLeft.setPower(0.5);
    backRight.setPower(0.5);
   
   } else if (-gamepad1.right_stick_x > 0) {
    frontLeft.setPower(-0.5);
    frontRight.setPower(0.5);
    backLeft.setPower(-0.5);
    backRight.setPower(-0.5);
   
   } else {
    
    frontLeft.setPower(0);
   frontRight.setPower(0);
   backLeft.setPower(0);
   backRight.setPower(0);
   
   }
   
    
    
   
   
   
   
   
   
}

        }
    }
}


