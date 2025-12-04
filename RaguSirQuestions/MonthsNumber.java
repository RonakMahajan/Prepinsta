package RaguSirQuestions;

import java.util.Scanner;

public class MonthsNumber {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.println("Enter month number");
    int m=sc.nextInt();
    if(m>=1 && m<=12)
    {
        System.out.println(m+ "  is a valid month");
    }
    else
    {
        System.out.println(m+ "is a invalid month");
    }
    sc.close(); 
    }
  
    
}
