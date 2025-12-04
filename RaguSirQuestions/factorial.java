package RaguSirQuestions;

public class factorial {
    public static int factorial(int n){

        int fact=1;
        while (n>1) 
        {
            fact=fact*n;
            n--;
            
        }
        return fact;
    }
    public static void main(String[] args) {
        int n=3;
        System.out.println(factorial(n));
    }
}
