package RaguSirQuestions;

public class palidram {
         public static int reverse(int num)
        { int rev=0;
            while (num!=0) {
                int digit=num%10;
               rev=rev*10+ digit ;
               num=num/10;
    
            }
               return  rev;
    
}
  public static boolean ispalidram(int num)
  {
    return num==reverse(num);
  }
public static void main(String[] args) {
    int n=121;
    System.out.println(ispalidram(n));
}
}
