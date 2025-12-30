// Wrapper class for launch parameters: angle and velocity
class LaunchParams {
    double angle;
    double velocity;

    public LaunchParams(double angle, double velocity) {
        this.angle = angle;
        this.velocity = velocity;
    }
}

public class App {

    // Gravitational constant
    public static final double gravity = 9.81; // Acceleration due to gravity in m/s^2
    
    // Testing the code
    public static void main(String[] args) throws Exception {

        // Example usage parameters, optimistic scenario. Distance in meters, angle in radians
        double testHorizontal = 3;
        double testVertical = 0.5;
        double testAngle = Math.toRadians(30);

        // Calculate launch parameters
        LaunchParams params = calculateLaunchPositionOptimistic(testHorizontal, testVertical, testAngle);
        
        // Print answers
        System.out.println("Calculated angle (deg): " + Math.toDegrees(params.angle));
        System.out.println("Calculated velocity: " + params.velocity);



        // Example usage parameters, optimistic scenario. Distance in meters, angle in radians
        testHorizontal = 2.5;
        testVertical = 0.6;
        double testLaunchAngle = Math.toRadians(45);

        // Calculate launch parameters
        double testVelocity = calculateLaunchPositionRealistic(testHorizontal, testVertical, testLaunchAngle);
        
        // Print answers
        System.out.println("Calculated velocity, v2: " + testVelocity);
    }

    // Launch calculator in optimistic scenario: launch angle can be controlled
    public static LaunchParams calculateLaunchPositionOptimistic(double horizontalDistance, double verticalDistance, double targetAngle) {
        
        // Method expects distances in meters, and angle in radians; 
        // Returns velocity in m/s and angle in radians.

        // Coefficients of desired parabolic trajectory
        double a_param = (Math.tan(targetAngle) + verticalDistance / horizontalDistance) / horizontalDistance;
        double b_param = Math.tan(targetAngle) + 2 * verticalDistance / horizontalDistance;

        // Launch coefficients
        double theta = Math.atan(b_param);
        double velocity = Math.sqrt(gravity * (1 + Math.pow(b_param, 2)) / (2 * a_param));

        // Wrap into class and return
        return new LaunchParams(theta, velocity);

    }

    // Launch calculator in realistic scenario: launch angle is fixed
    public static double calculateLaunchPositionRealistic(double horizontalDistance, double verticalDistance, double launchAngle) {
        
        // Method expects distances in meters, and angle in radians; 
        // Returns velocity in m/s.

        // Coefficient of desired parabolic trajectory
        double a_param = (Math.tan(launchAngle) - verticalDistance / horizontalDistance) / horizontalDistance;

        // Launch velocity
        double velocity = Math.sqrt(gravity / (2 * a_param)) / Math.cos(launchAngle);

        // Return
        return velocity;
    }
}
