
import java.util.Scanner;

class week4 {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // ----------- Odd and Even Numbers -----------

        // Get input number
        int number = input.nextInt();

        // Check for natural number and print odd/even
        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is Even");
                } else {
                    System.out.println(i + " is Odd");
                }
            }
        }

        // ----------- Employee Bonus -----------

        // Get salary and years of service
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        // Calculate bonus
        double bonus = 0;
        if (yearsOfService > 5) {
            bonus = 0.05 * salary;
        }

        // Print bonus
        System.out.println("Bonus amount = " + bonus);

        // ----------- Multiplication Table (6 to 9) -----------

        // Get number input
        int tableNumber = input.nextInt();

        // Print table from 6 to 9
        for (int i = 6; i <= 9; i++) {
            System.out.println(tableNumber + " * " + i + " = " + (tableNumber * i));
        }

        // ----------- FizzBuzz (For Loop) -----------

        // Get input number
        int fizzNumber = input.nextInt();

        // Check positive and run loop
        if (fizzNumber > 0) {
            for (int i = 1; i <= fizzNumber; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % 3 == 0) {
                    System.out.println("Fizz");
                } else if (i % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(i);
                }
            }
        }

        // ----------- FizzBuzz (While Loop) -----------

        int counter1 = 1;

        while (counter1 <= fizzNumber && fizzNumber > 0) {
            if (counter1 % 3 == 0 && counter1 % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (counter1 % 3 == 0) {
                System.out.println("Fizz");
            } else if (counter1 % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(counter1);
            }
            counter1++;
        }

        // ----------- Youngest and Tallest -----------

        // Get ages
        int ageAmar = input.nextInt();
        int ageAkbar = input.nextInt();
        int ageAnthony = input.nextInt();

        // Get heights
        double heightAmar = input.nextDouble();
        double heightAkbar = input.nextDouble();
        double heightAnthony = input.nextDouble();

        // Find youngest
        if (ageAmar <= ageAkbar && ageAmar <= ageAnthony) {
            System.out.println("Amar is the youngest");
        } else if (ageAkbar <= ageAmar && ageAkbar <= ageAnthony) {
            System.out.println("Akbar is the youngest");
        } else {
            System.out.println("Anthony is the youngest");
        }

        // Find tallest
        if (heightAmar >= heightAkbar && heightAmar >= heightAnthony) {
            System.out.println("Amar is the tallest");
        } else if (heightAkbar >= heightAmar && heightAkbar >= heightAnthony) {
            System.out.println("Akbar is the tallest");
        } else {
            System.out.println("Anthony is the tallest");
        }

        // ----------- Factors (For Loop) -----------

        // Get number input
        int factorNumber = input.nextInt();

        if (factorNumber > 0) {
            for (int i = 1; i < factorNumber; i++) {
                if (factorNumber % i == 0) {
                    System.out.println(i);
                }
            }
        }

        // ----------- Factors (While Loop) -----------

        int counter2 = 1;

        while (counter2 < factorNumber && factorNumber > 0) {
            if (factorNumber % counter2 == 0) {
                System.out.println(counter2);
            }
            counter2++;
        }

        // ----------- Greatest Factor (For Loop) -----------

        int numberGF = input.nextInt();
        int greatestFactor = 1;

        for (int i = numberGF - 1; i >= 1; i--) {
            if (numberGF % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        System.out.println("Greatest factor = " + greatestFactor);

        // ----------- Greatest Factor (While Loop) -----------

        int counter3 = numberGF - 1;
        int greatestFactor2 = 1;

        while (counter3 >= 1) {
            if (numberGF % counter3 == 0) {
                greatestFactor2 = counter3;
                break;
            }
            counter3--;
        }

        System.out.println("Greatest factor = " + greatestFactor2);

        // Close scanner
        input.close();
    }
}