//Q1 NUMBER IS POSITIVE OR NEGATIVE

// q2 Check the number is even or odd

// public class Nubmers {
  
//        public static int  evenOdd(int n)
//        {
      
//        if(n%2==0)
//     {
//       System.out.println("Nuber is even number ");
//     }
//     else 
//     {
//         System.out.println("Number is odd  number");
//     }
//     return n;

//     }
   
//     public static void main(String[] args) {
//         int n=7;
//      System.out.println(evenOdd(n));

//     }

//}



//-----------------------------------------------------------------------
// 3 SUM OF FIRST N NATURAL NUMBER


// import java.util.Scanner;

// public class Nubmers {

//   public static int sum(int n)
//   {
//     int sum=0;
//     for(int i=0;i<=n;i++)
//     {
      
//       sum=sum+i;
//     }
//     return sum;
//   }
//   public static void main(String[] args) {
//    Scanner sc=new Scanner(System.in);
//    System.out.println("enter a  number for see sum of that numbr");
//   int n=sc.nextInt();
//   int sum= sum( n);

//   System.out.println(sum);
  
//   }  
// }


//Q4Sum of N natural numbers:
//sam as threeed question 

//Q5 Sum of numbers in a given range:

// public class Nubmers {

//     public static int sumInRange(int start ,int end)
//     {
//         int sum=0;
//         for (int i = start; i <=end; i++) {
//         sum=sum+i;
        
//         }
//         return sum;
//     }
//     public static void main(String[] args) {
//         int start=1;
//         int end=5;
//         int sum=sumInRange(start, end);
//         System.out.println(sum);
//     }
// }

//Q6 Greatest of two numbers: 

// public class Nubmers {

//     public static int greatestOfTwo(int a ,int b)
//     {
//         if (a>b) {
//             return a;
//         } else {
//             return b;
//         }
//     }
//     public static void main(String[] args) {
//         int a=10;
//         int b=20;
//        int greatest= greatestOfTwo(a, b);
//        System.out.println(greatest);
//     }
// }
//Q7 Greatest of the Three numbers:
// public class Numbers {

//     public static int greatestOfThree   (int a ,int b ,int c)
//     {
//         if (a>=b && a>=c) {
//             return a;
//         } 
//         else if (b>=a && b>=c) {
//             return b;
//         }
//         else {
//             return c;
//         }
//     }

//     public static void main(String[] args) {
//         int a=10;
//         int b=20;
//         int c=15;
//        int greatest= greatestOfThree(a, b,c);
//        System.out.println(greatest);
//     }
// }        


//-----------------------------------------------------------------------

//Q9 Check the year is leap Year Or Not
// public class LeapYearChecker {
//     public static boolean isLeapYear(int year) {
//         // A year is a leap year if:
//         // - It is divisible by 4 AND
//         // - (It is NOT divisible by 100 OR it is divisible by 400)
//         return (year % 4 == 0) && (year % 100 == 0 || year % 400 == 0);

  
//     }
//     public static void main(String[] args) {
//         int year = 2025; // Example year
//         if (isLeapYear(year)) {
//             System.out.println(year + " is a leap year.");
//         } else {
//             System.out.println(year + " is not a leap year.");
//         }
//     }
// }

//-----------------------------------------------------------------------
//Q10 Check the nuber is prime  number or not

// public class Numbers {


//     public static void CheckPrime(int n) {
//         if (n <= 1) { // Numbers less than or equal to 1 are not prime
//             System.out.println(n + " is not a prime number.");
//         } else {
//             // Check divisors from 2 to the square root of n
//             boolean isPrime = true; // Assume number is prime initially
//             for (int i = 2; i <= Math.sqrt(n); i++) {
//                 if(n % i == 0) { // If n is divisible by i, it is not prime
//                     isPrime = false;
//                     break;
//                 }
//             }

//             // Print result based on whether it's prime or not
//             if (isPrime) {
//                 System.out.println(n + " is a prime number.");
//             } else {
//                 System.out.println(n + " is not a prime number.");
//             }
//         }
//     }
// }

//     public static void main(String[] args) {

//         CheckPrime(3); // Expected: 3 is a prime number
//         CheckPrime(2); // Expected: 2 is a prime number
//         CheckPrime(6); // Expected: 4 is not a prime number
//     }
// }

//-----------------------------------------------------------------------
// Q11 ptint prime number in given range
//    public class Numbers {

//     public static void CheckPrime(int n) {
//         if (n <= 1) { // Numbers less than or equal to 1 are not prime
//             System.out.println(n + " is not a prime number.");
//         } else {
//             boolean isPrime = true; // Assume the number is prime initially
//             for (int i = 2; i <= Math.sqrt(n); i++) {
//                 if (n % i == 0) { // If n is divisible by i, it is not prime
//                     isPrime = false;
//                     break;
//                 }
//             }

//             if (isPrime) {
//                 System.out.println(n + " is a prime number.");
//             } else {
//                 System.out.println(n + " is not a prime number.");
//             }
//         }
//     }

//     // Method to print all prime numbers in a given range
//     public static void printPrimesInRange(int start, int end) {
//         System.out.println("Prime numbers between " + start + " and " + end + " are:");
//         for (int i = start; i <= end; i++) {
//             CheckPrime(i);  // Check and print if the number is prime
//         }
//     }
//     public static void main(String[] args) {
//         int start = 10;
//         int end = 50;
//         printPrimesInRange(start, end);  // Find prime numbers in the range [10, 50]
//     }
// }
//-----------------------------------------------------------------------


// Q12 sum of digit of a number

// import java.util.Scanner;

// public class Numbers {

//     public static int sumOfDigit(int num)
// {  
//     int sum=0;
//      while (num !=0) {
//         sum +=num%10; 
//         num=num/10; 
//      }

//     return sum;
// }
// public static void main(String[] args) {
//     Scanner Scanner=new Scanner(System.in);
//     System.out.println("Enter a digit for see sum of digit");
//     int num=Scanner.nextInt();
//     int sum=sumOfDigit(num);
//     System.out.println(sum);
// }
    
// }

//Q13 reverse of a number

// public class Numbers {

//     public static int reverse(int num)
//     { int rev=0;
//         while (num!=0) {
//             int digit=num%10;
//            rev=rev*10+ digit ;
//            num=num/10;

//         }
//            return  rev;
//     }
//     public static void main(String[] args) {
//         int num=123;
//        int rev= reverse(num);
//        System.out.println(rev+" this is reverse number ");
//     }
// }

//Q14 palidrma number
//  public class Numbers {
  
//     public static int reverse(int num)
//     { int rev=0;
//         while (num!=0) {
//             int rem=num%10;
//            rev=rev*10+ rem ;
//            num=num/10;

//         }
//            return  rev;

// }
// public static boolean ispalidram(int num)
//   {
//     return num==reverse(num);
//   }
// public static void main(String[] args) {
//     int n=121;
//     System.out.println(ispalidram(n));
// }
// }

//-----------------------------------------------------------------------

// q15 armistrong number


// import java.util.Scanner;

// public class Number {
//     // Method to check if a number is Armstrong or not
//     public static boolean isArmstrong(int number) {
//         int originalNumber = number;
//         int sum = 0;
//         int digits = String.valueOf(number).length();

//         while (number > 0) {
//             int lastDigit = number % 10;
//             sum += Math.pow(lastDigit, digits);
//             number /= 10;
//         }

//         return sum == originalNumber;
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
        
//         System.out.print("Enter a number: ");
//         int num = scanner.nextInt();

//         if (isArmstrong(num)) {
//             System.out.println(num + " is an Armstrong number.");
//         } else {
//             System.out.println(num + " is NOT an Armstrong number.");
//         }

//         scanner.close();
//     }
// }

//-----------------------------------------------------------------------
// q 16 arminstrong number in a given range

// import java.util.Scanner;

// public class ArmstrongInRange {
//     // Function to check if a number is Armstrong
//     static boolean isArmstrong(int num) {
//         int originalNum = num, sum = 0, digits = 0;
        
//         // Count digits
//         int temp = num;
//         while (temp > 0) {
//             temp /= 10;
//             digits++;
//         }

//         // Calculate sum of digits raised to power
//         temp = num;
//         while (temp > 0) {
//             int digit = temp % 10;
//             sum += Math.pow(digit, digits);
//             temp /= 10;
//         }

//         return sum == originalNum;
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         // Get range input from user
//         System.out.print("Enter lower bound: ");
//         int lower = scanner.nextInt();
//         System.out.print("Enter upper bound: ");
//         int upper = scanner.nextInt();
        
//         System.out.println("Armstrong numbers in range " + lower + " to " + upper + ":");
//         for (int i = lower; i <= upper; i++) {
//             if (isArmstrong(i)) {
//                 System.out.print(i + " ");
//             }
//         }
        
//         scanner.close();
//     }
// }

//-----------------------------------------------------------------------
// q17 febonic series up to nth term


// import java.util.Scanner;

// public class FibonacciSeries {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         // Take user input for 'n'
//         System.out.print("Enter the number of terms: ");
//         int n = sc.nextInt();
        
//         // Validate input
//         if (n <= 0) {
//             System.out.println("Please enter a positive number.");
//         } else {
//             System.out.println("Fibonacci Series up to " + n + " terms:");
//             printFibonacci(n);
//         }
        
//         sc.close();
//     }

//      // Function to print Fibonacci Series using Iteration
//     public static void printFibonacci(int n) {
//         int a = 0, b = 1, c;
        
//         for (int i = 1; i <= n; i++) {
//             System.out.print(a + " "); // Print the current term
//             c = a + b; // Calculate the next term
//             a = b; // Move a to the next position
//             b = c; // Move b to the next position
//         }
//         System.out.println();
//     }
// }
//-----------------------------------------------------------------------
// q 18 Find the Nth Term of the Fibonacci Series 
// import java.util.Scanner;

// public class FibonacciNthTerm {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         // Taking input
//         System.out.print("Enter the value of N: ");
//         int n = sc.nextInt();

//         if (n <= 0) {
//             System.out.println("Please enter a positive integer.");
//         } else {
//             System.out.println("The " + n + "th Fibonacci number is: " + findFibonacci(n));
//         }

//         sc.close();
//     }

//     // Function to find Nth Fibonacci term using iteration
//     public static int findFibonacci(int n) {
//         if (n == 1) return 0; // First Fibonacci number
//         if (n == 2) return 1; // Second Fibonacci number

//         int a = 0, b = 1, c = 0;
//         for (int i = 3; i <= n; i++) {
//             c = a + b; // Compute next term
//             a = b; // Move forward
//             b = c;
//         }
//         return c;
//     }
// }

//-----------------------------------------------------------------------

// q 19  factorial of a number
// public class factorial {
//     public static int factorial(int n){

//         int fact=1;
//         while (n>1) 
//         {
//             fact=fact*n;
//             n--;
            
//         }
//         return fact;
//     }
//     public static void main(String[] args) {
//         int n=3;
//         System.out.println(factorial(n));
//     }
// }


//-----------------------------------------------------------------------
// q 20 power of a number


// public class powerOFANumber {
//     public static void main(String[] args) {
//         double n=Math.pow(2, 3);
//         System.out.println(n);
//     }
// }

// public class powerOFANumber {

//     public static int power(int n, int p) {
//         int result = 1;
//         for (int i = 0; i < p; i++) {
//             result *= n;
//         }
//         return result;
//     }
    
//     public static void main(String[] args) {
//         System.out.println(power(2, 3)); // Output: 8
//     }
// }

//-----------------------------------------------------------------------
// Q21 factors of anumber
// public class FactorsOfNumber {
//     public static void main(String[] args) {
//         int n = 36; // Fixed number (Change this as needed)
        
//         System.out.println("Factors of " + n + " are: ");
//         findFactors(n);
//     }

//     // Function to find and print factors of a number
//     public static void findFactors(int n) {
//         for (int i = 1; i <= n; i++) {
//             if (n % i == 0) {
//                 System.out.print(i + " ");
//             }
//         }
//         System.out.println();
//     }
// }
//-----------------------------------------------------------------------

// Q22 find prime factors of a number

// public class SimplePrimeFactors {
//     public static void main(String[] args) {
//         int n = 36; // You can change this number
//         System.out.println("Prime Factors of " + n + " are:");
//         findPrimeFactors(n);
//     }

//     public static void findPrimeFactors(int n) {
//         for (int i = 2; i <= n; i++) { // Start from 2
//             while (n % i == 0) {  // If 'i' divides 'n' completely
//                 System.out.print(i + " "); // Print 'i'
//                 n = n / i; // Reduce 'n'
//             }
//         }
//         System.out.println(); // Move to next line
//     }
// }

//-----------------------------------------------------------------------
// Q23 strong number

// public class StrongNumber {
//     // Method to calculate factorial of a digit
//     public static int factorial(int num) {
//         int fact = 1;
//         for (int i = 1; i <= num; i++) {
//             fact *= i;
//         }
//         return fact;
//     }

//     // Method to check if a number is Strong or not
//     public static boolean isStrong(int number) {
//         int originalNumber = number;
//         int sum = 0;

//         while (number > 0) {
//             int lastDigit = number % 10;
//             sum += factorial(lastDigit); // Add factorial of each digit
//             number /= 10;
//         }

//         return sum == originalNumber;
//     }

//     public static void main(String[] args) {
//         int num = 145; // Predefined number

//         if (isStrong(num)) {
//             System.out.println(num + " is a Strong number.");
//         } else {
//             System.out.println(num + " is NOT a Strong number.");
//         }
//     }
// }

//-----------------------------------------------------------------------
// q 24 perfect number

// public class PerfectNumber {
//     public static void main(String[] args) {
//         int n = 28; // You can change this number
//         System.out.println(n + " is a perfect number? " + isPerfectNumber(n));
//     }

//     public static boolean isPerfectNumber(int n) {
//         int sum = 0; // To store the sum of divisors

//         for (int i = 1; i < n; i++) { // Loop from 1 to n-1
//             if (n % i == 0) { // Check if 'i' is a divisor
//                 sum += i; // Add to sum
//             }
//         }
        
//         return sum == n; // If sum of divisors equals n, it's perfect
//     }
// }

//-----------------------------------------------------------------------
// q 25 perfect square
// public class PerfectSquare {
//     public static void main(String[] args) {
//         int n = 25; // Change this number to test
//         System.out.println(n + " is a perfect square? " + isPerfectSquare(n));
//     }

//     public static boolean isPerfectSquare(int n) {
//         int sqrt = (int) Math.sqrt(n); // Find square root
//         return (sqrt * sqrt == n); // Check if square of sqrt is equal to n
//     }
// }
//-----------------------------------------------------------------------

// q 26 Automorphic number 

// public class AutomorphicNumber {
//     public static void main(String[] args) {
//         int n = 25; // Change this number to test
//         System.out.println(n + " is an Automorphic number? " + isAutomorphic(n));
//     }

//     public static boolean isAutomorphic(int n) {
//         int square = n * n; // Find square of the number
//         return (square % 10 == n % 10); // Check if last digit matches
//     }
// }

//-----------------------------------------------------------------------
// q 27 harshed number


// public class HarshadNumber {
//     public static void main(String[] args) {
//         int n = 18; // Change this number to test
//         System.out.println(n + " is a Harshad number? " + isHarshad(n));
//     }

//     public static boolean isHarshad(int n) {
//         int sum = sumOfDigits(n); // Find sum of digits
//         return (n % sum == 0); // Check divisibility
//     }

//     public static int sumOfDigits(int n) {
//         int sum = 0;
//         while (n > 0) {
//             sum += n % 10; // Add last digit
//             n /= 10; // Remove last digit
//         }
//         return sum;
//     }
// }

//-----------------------------------------------------------------------
// q 28 Abundant number 


// public class AbundantNumber {
//     public static void main(String[] args) {
//         int n = 12; // Change this number to test
//         System.out.println(n + " is an Abundant Number? " + isAbundant(n));
//     }

//     public static boolean isAbundant(int n) {
//         int sum = 0; 

//         // Find divisors (excluding the number itself)
//         for (int i = 1; i < n; i++) {
//             if (n % i == 0) {
//                 sum += i;
//             }
//         }

//         return sum > n; // Check if sum is greater than the number
//     }
// }

//-----------------------------------------------------------------------
// q 29 Friendly pair 
 
// public class FriendlyPair {
//     public static void main(String[] args) {
//         int num1 = 6, num2 = 28; // Change these numbers to test

//         if (isFriendly(num1, num2)) {
//             System.out.println(num1 + " and " + num2 + " are a Friendly Pair.");
//         } else {
//             System.out.println(num1 + " and " + num2 + " are NOT a Friendly Pair.");
//         }
//     }

//     public static boolean isFriendly(int a, int b) {
//         return sumOfDivisors(a) / a == sumOfDivisors(b) / b;
//     }

//     public static int sumOfDivisors(int n) {
//         int sum = 0;
//         for (int i = 1; i <= n; i++) { // Find divisors
//             if (n % i == 0) {
//                 sum += i;
//             }
//         }
//         return sum;
//     }
// }
//total 29 questions of number system completed prepinsta

import java.lang.Math;
public class Numbers {


  public static int countdigitinaNumber(int digit)
  { int Count=0;
    while (digit!=0) {
     
      digit=digit/10;
       Count ++;

    }
    return Count;
  }
//153
  public static int sumAndPowerofdigt(int num)
  {
    int sum=0; int originlNumer=num; int digit=countdigitinaNumber(num);
    while (num>0) {
      int lastdigit=num%10;
      sum=sum+(int)Math.pow(lastdigit,digit);
      num=num/10;
      
       
    }

    System.out.println("armstrong number in given range is ");
    if(originlNumer==sum)
      {
      //  System.out.println(originlNumer);
        return originlNumer;
        
      }
      else
      {
        System.out.println("this is not armstrong number"+originlNumer);
      }
   return sum;
    }
    
    public static void range(int start ,int end)
    {
      for (int i = start; i <=end; i++) {

        sumAndPowerofdigt(i);
        System.out.println(i+" ");
      }
    
    }

  public static void main(String[] args) {
    
    int n=153;
  //  System.out.println(countdigitinaNumber(n)); 
   // System.out.println(sumAndPowerofdigt(n));
    range(2, 153);

  
  }
}