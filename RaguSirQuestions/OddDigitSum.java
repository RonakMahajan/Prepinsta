package RaguSirQuestions;

public class OddDigitSum {
    public static int  OddDigitSum(int n)
    { 
        int sum=0;
        while (n!=0) 
        {
            if((n%10)%2!=0)
             sum+=n%10;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int n=1351;
        System.out.println(OddDigitSum(n));
    }
   
}
