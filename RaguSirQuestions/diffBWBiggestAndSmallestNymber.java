package RaguSirQuestions;
// diffren between biggst and smallest number in a digit
public class diffBWBiggestAndSmallestNymber {
    public static int  diffBWBiggestAndSmallestNymber(int n)
    {
        int max=n%10;
        int min=n%10;
        while (n!=0) {
            if(n%10>max)
            max=n%10;
            if(n%10<min)
            min=n%10;
            n=n/10;
            
        }
        return max-min;
    }
    public static void main(String[] args) {
        System.out.println(diffBWBiggestAndSmallestNymber(6234));
    }
    
}
