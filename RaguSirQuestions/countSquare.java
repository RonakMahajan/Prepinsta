package RaguSirQuestions;
//DAM to return sum of square of each digits
public class countSquare {
    public static int countSquare(int n)
    { 
        int sum=0;
        while (n!=0) {
            sum+=(n%10*n%10);
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int n=123;
        System.out.println(countSquare(n));
    }
  
    
}
