package RaguSirQuestions;

public class productOfANumber {

     public static int product(int digit)
     {
      int  product=1;
      while (digit!=0) {
        product*=digit%10;
       digit=digit/10;
        
      }
      return product;

     }
    public static void main(String[] args) {
        int num=345;
System.out.println(product(num));        
    }
}