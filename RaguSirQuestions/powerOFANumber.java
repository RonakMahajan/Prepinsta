package RaguSirQuestions;

// public class powerOFANumber {
//     public static void main(String[] args) {
//         double n=Math.pow(2, 3);
//         System.out.println(n);
//     }
// }

public class powerOFANumber {

    public static int power(int n, int p) {
        int result = 1;
        for (int i = 0; i < p; i++) {
            result *= n;
        }
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println(power(2, 3)); // Output: 8
    }
}
    
