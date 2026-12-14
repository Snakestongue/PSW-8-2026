//Group 4 - Intermediate Java Logic!
package frc.robot.subsystems;

public class group3 {
    // checkEmergency():
    // If emergency is true, print stop robot
    // else, check whether the robot is moving too fast (speed > 5).
    // If it is, print slow
    // Otherwise, print robot good!

    // 2. checkBattery():
    // If battery is below 15, print need battery
    // If battery is between 15 and 30 print low battery
    // If battery is between 31 and 60 print medium battery
    // If battery is above 60, print high battery!

    // 3. checkPiece():
    // If robot has a piece, print time to score
    // Otherwise, print no piece found

    // 4. checkDistance():
    // If distance is less than 10, print back up
    // If distance is between 10 and 30 print "perfect"
    // If distance is above 30, print too far
    // Additionally, if distance is exactly 0, print collision, oh no!


    //pre-designed variables
    int distance = 45;
    int battery = 30;
    int speed = 6;

    boolean hasPiece = true;
    boolean pieceSecured = false;
    boolean emergency = false;

    public void checkEmergency() {

    }

    public void checkBattery() {

    }

    public void checkPiece() {

    }

    public void checkDistance() {

    }

}