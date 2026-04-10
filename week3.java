
import java.util.Scanner;

class week3 {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // ----------- Triangle Angle Check -----------

      
        int x = input.nextInt();
        int y = input.nextInt();
        int z = input.nextInt();

        // Calculate sum of angles
        int sumOfAngles = x + y + z;

        // Print sum of angles
        System.out.println("The given angles " + x + ", " + y + ", " + z + " add to " + sumOfAngles);

        // Check if angles form a triangle
        if (sumOfAngles == 180) {
            System.out.println("The given angles are internal angles of a Triangle");
        } else {
            System.out.println("The given angles are not internal angles of a Triangle");
        }

        // ----------- Sum of Digits -----------

        // Get integer input for number
        int origNumber = input.nextInt();

        // Initialize variables for calculation
        int number = origNumber;
        int sum = 0;

        // Loop to calculate sum of digits
        while (number != 0) {
            int digit = number % 10; // Extract last digit
            sum += digit;            // Add digit to sum
            number = number / 10;    // Remove last digit
        }

        // Print result
        System.out.println("The sum of digit of number:" + origNumber + " = " + sum);

        // Close scanner
        input.close();
    }
}