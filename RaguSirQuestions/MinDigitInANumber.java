package RaguSirQuestions;

public class MinDigitInANumber {
    public static int MinDigitInANumber(int n)
    { int minDigit=n/10;
        while (n!=0) {
            if(n%10<minDigit)
            minDigit=n%10;
            n=n/10;
        }       
        return minDigit;
    }
    public static void main(String[] args) {
        int n=23411;
        System.out.println(MinDigitInANumber(n));
    }
}
