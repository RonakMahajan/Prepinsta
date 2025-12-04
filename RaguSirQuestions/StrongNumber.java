package RaguSirQuestions;

public class StrongNumber {
    // Method to calculate factorial of a digit
    public static int factorial(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    // Method to check if a number is Strong or not
    public static boolean isStrong(int number) {
        int originalNumber = number;
        int sum = 0;

        while (number > 0) {
            int lastDigit = number % 10;
            sum += factorial(lastDigit); // Add factorial of each digit
            number /= 10;
        }

        return sum == originalNumber;
    }

    public static void main(String[] args) {
        int num = 145; // Predefined number

        if (isStrong(num)) {
            System.out.println(num + " is a Strong number.");
        } else {
            System.out.println(num + " is NOT a Strong number.");
        }
    }
}