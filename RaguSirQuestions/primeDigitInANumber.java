package RaguSirQuestions;

public class primeDigitInANumber {
    public static int primeDigitInANumber(int n)
    {
        int count=0;
        while (n!=0) {
            int p=n%10;
            if(p==2||p==3|| p==7 || p==9)
              count++;
            
            n=n/10;            
        }
        return count;
    }
    public static void main(String[] args) {
        int  n=12345;
        System.out.println(primeDigitInANumber(n));
    }
}
 