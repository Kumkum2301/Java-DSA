//if-else statment-------------------------------------------------------------------------
import java.util.Scanner;
//  public class Thirdclass {
//     public static void main (String[]args) {
//         Scanner sc = new Scanner (System.in);
//         int age = sc.nextInt();
//         if (age >18){
//             System.out.println("this is adult");
//         }
//         else {
//             System.out.println("this is not adult");

//         }
//          sc.close();
//     }
// }
//odd-even number ----------------------------------------------------------------------
// public class Thirdclass {
//     public static void main (String[]args){
//         Scanner sc = new Scanner (System.in);
//         int x = sc.nextInt();
//         if (x % 2 == 0){
//             System.out.println("Even number");
//         }
//         else {
//             System.out.println("Odd number");
//             sc.close();

//         }
//     }
// }
// Comparision of 2 numbers---------------------------------------------------------------------
// public class Thirdclass {
//     public static void main (String [] args){
//         Scanner sc = new Scanner (System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         if (a==b){
//             System.out.println("equal");
//         }
//         else {
//             if (a>b){
//                 System.out.println("a is greater");
//             }
//             else{
//                 System.out.println("a is lesser");

//             }
//         }
        
//     }
// }
//use of Switch and Break statement----------------------------------------------------------------------
public class Thirdclass {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        int button = sc.nextInt();
        switch (button){
            case 1:System.out.println("Hello");
            break;
            case 2:System.out.println("Namaste");
            break;
            case 3:System.out.println("Bonjure");
            break;
            default: System.out.println("Invalid button");


            
        }
    }
}