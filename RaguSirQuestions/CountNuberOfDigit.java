package RaguSirQuestions;

public class CountNuberOfDigit {

    public static int count(int digit)
    {
        int count=0;
        while (digit!=0) {
        digit=digit/10;
        count++;
            
        }
        return count;
    }
    public static void main(String[] args) {
        int num=1890998;
        System.out.println(count(num));
    }
}