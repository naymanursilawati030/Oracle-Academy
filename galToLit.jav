package galToLit;

import java.util.Scanner;

public class GalToLit {
    public static void main(String[] args) {
        // Declare variables
        double gallons = 0;
        double liters = 0;

        // Create Scanner instance and prompt user
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of gallons: ");
        gallons = in.nextDouble();

        // Perform calculation
        liters = gallons * 3.785;

        // Output the result to the user
        System.out.println(gallons + " gallons equals " + liters + " liters");
        
        // Close the scanner to prevent resource leaks
        in.close();
    }
}