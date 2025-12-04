package starPattern;

// q 24 print star pattern APNA CLOLLEAGE CODING 
// class star{
//     public static void main(String[] args) {
//         for(int i=1;i<=4;i++)
//         {
//             for(int j=1;j<=5;j++)
//             {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


class starpattern{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}