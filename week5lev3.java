import java.util.Scanner;

class week5lev3 {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // ----------- Level3: Digit Frequency -----------

        // Take input number
        int number = input.nextInt();

        // Copy number to temp variable
        int temp = number;

        // Find count of digits
        int count = 0;
        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        // Define array to store digits
        int[] digits = new int[count];

        // Reset temp
        temp = number;

        // Store digits in array
        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp = temp / 10;
        }

        // Define frequency array for digits 0-9
        int[] frequency = new int[10];

        // Calculate frequency
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display frequency of each digit
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " occurs " + frequency[i] + " times");
            }
        }

        // Close scanner
        input.close();
    }
}
