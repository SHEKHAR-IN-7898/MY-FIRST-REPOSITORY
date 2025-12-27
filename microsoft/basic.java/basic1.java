import java.util.Scanner; // Import the Scanner class to read user input

public class ModulusCalculator {

    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the first number
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt(); // Read the first integer input

        // Prompt the user to enter the second number
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt(); // Read the second integer input

        // Check if the second number is zero to prevent division by zero error
        if (num2 == 0) {
            System.out.println("Error: Cannot calculate modulus with zero as the divisor.");
        } else {
            // Calculate the modulus
            int modulusResult = num1 % num2;

            // Print the result to the console
            System.out.println("The modulus of " + num1 + " and " + num2 + " is: " + modulusResult);
        }

        // Close the scanner to release system resources
        scanner.close();
    }
}