// Advanced pattern questions----------------------------------------------------------------
// Butterfly pattern--------------------------
// public class Sixthclass {
//     public static void main(String[] args) {
//         int n =4;
//         //upper half
//         for (int i=1; i<=n; i++){
//         //first part
//         for (int j=1; j<=i; j++){
//             System.out.print("*");
//         }
//         //spaces
//         int spaces = 2 * (n-i);
//         for (int j=1; j<=spaces; j++){
//             System.out.print(" ");
//         }
//         //second part
//         for (int j=1; j<=i; j++){
//             System.out.print ("*");
//         }
//         System.out.println();
//         }
//         //Lower half
//         for (int i=n; i>=1; i--){
//         //first part
//         for (int j=1; j<=i; j++){
//             System.out.print("*");
//         }
//         //spaces
//         int spaces = 2 * (n-i);
//         for (int j=1; j<=spaces; j++){
//             System.out.print(" ");
//         }
//         //second part
//         for (int j=1; j<=i; j++){
//             System.out.print ("*");
//         }
//         System.out.println();
//         }
//    }
// }
// Solid Rhombus pattern--------------------------
// public class Sixthclass {
//     public static void main(String[] args) {
//         int n =5;
//         for (int i=1; i<=n; i++){
//             //spaces
//             for (int j=1; j<=n-i; j++){
//                 System.out.print(" ");
//             }
//             //stars
//             for (int j=1; j<=5; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//       }
//     }
// }
// Number Pyramid pattern-------------------------
//    public class Sixthclass {
//     public static void main(String[] args) {
//         int n =5;
//         for (int i=1; i<=n; i++){
//         //spaces
//         for (int j=1; j<=n-i; j++){
//             System.out.print(" ");
//         }
//         //numbers--> print row no. , row no. times
//         for (int j=1; j<=i; j++){
//             System.out.print(i + " ");
//           }
//         System.out.println();
//         }
//     }
// }
// Palindromic pattern-------------------------
//    public class Sixthclass {
//     public static void main(String[] args) {
//         int n =5;
//         for (int i=1; i<=n; i++){
//         //spaces
//         for (int j=1; j<=n-i; j++){
//             System.out.print(" ");
//         }
//         // 1st half numbers
//         for (int j=i; j>=1; j--){
//             System.out.print(j);
//         }
//         // 2nd half numbers
//         for (int j=2; j<=i; j++){
//             System.out.print(j);
//         }
//         System.out.println();
//         }
//      }
//    }
// Diamond pattern-------------------------
//    public class Sixthclass {
//     public static void main(String[] args) {
//         int n = 4;
//         // Upper half of diamond
//         for (int i=1; i<=n; i++){
//         //spaces
//         for (int j=1; j<=n-i; j++){
//             System.out.print(" ");
//         }
//         // stars
//         for (int j=1; j<=2*i-1; j++){
//             System.out.print("*");
//         }
//         System.out.println();
//         }
//         // Lower half of diamond
//         for (int i=n; i>=1; i--){
//         //spaces
//         for (int j=1; j<=n-i; j++){
//             System.out.print(" ");
//         }
//         // stars
//         for (int j=1; j<=2*i-1; j++){
//             System.out.print("*");
//         }
//         System.out.println();
//         }

//     }
// }



