package RaguSirQuestions;
// Q even number in a digit
public class CountEvenNumber {

    public static int countEven(int n)

    {
        int count=0;
        while (n!=0) {
            if((n%10)%2==0)
            count++;
            n=n/10;
            
        }
        return count;
    }
    public static void main(String[] args) {
       int c= countEven(34567);
       System.out.println(c);
    }
}