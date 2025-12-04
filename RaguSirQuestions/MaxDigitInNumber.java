package RaguSirQuestions;

public class MaxDigitInNumber {
    public static  int MaxDigitInNumber(int n)
    {
        int maxDigit=0;
        while (n!=0) {
            if(n%10>maxDigit)
            maxDigit=n%10;
            n=n/10;
        }
        return maxDigit;
    }
    public static void main(String[] args) {
        int n=123755;
        System.out.println(MaxDigitInNumber(n));
    }
    
}
