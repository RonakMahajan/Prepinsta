package RaguSirQuestions;

public class LeepYear {
    public static boolean isLeapYear(int year) {
        // A year is a leap year if:
        // - It is divisible by 4 AND
        // - (It is NOT divisible by 100 OR it is divisible by 400)
        return (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);
    }
    public static void main(String[] args) {
    

     int year = 2024; // Example year
         if (isLeapYear(year)) {
    System.out.println(year + " is a leap year.");
    } else {
     System.out.println(year + " is not a leap year.");
    }
    }

    }