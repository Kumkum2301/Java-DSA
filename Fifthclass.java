// Print the pattern of stars in the form of rectangle (solid rectangle)-------------------------------------
// import java.util.scanner;
// public class Fifthclass{
//     public static void main(String[] args) {
//         int n = 4;
//         int m = 5;
//     //outer loop
//     for (int i = 1; i<=n; i++){
//     //inner loop
//     for (int j = 1; j<=m; j++){
//         System.out.print("*");
//     }
//     System.out.println(); 
//     }    
//   }  
// }
// Print the pattern of stars in the form of rectangle (Hollow rectangle)-------------------------------------
// public class Fifthclass{
//     public static void main (String[]args){
//         int n = 4;
//         int m =5;
//      //outer loop 
//      for (int i = 1; i<=n; i++){
//      //inner loop
//      for (int j = 1; j<=m; j++){
//      //cell -> (i,j)
//      if (i ==1 || j == 1 || i == n || j == m){
//         System.out.print("*");
//        } else {
//         System.out.print(" ");
//        }     
//      }   
//         System.out.println();
//        }   
//     }
// }
// Print the pattern of stars in the form of rectangle (Half pyramid)-------------------------------------
// public class Fifthclass {
//     public static void main (String[]args){
//         int n = 4;
//     // outer loop 
//     for (int i=n; i>=1 ; i--){
//     // inner loop 
//     for (int j=1; j<=i; j++){
//         System.out.print("*");
//         }    
//     System.out.println();
//         }    
//     }
// }
//or-------------------
// public class Fifthclass {
//     public static void main (String[]args){
//         int n = 4;
//     //outer loop 
//       for (int i=1; i<=n; i++){
//     //inner loop -> space print
//       for ( int j=1; j<=n-1; j++){
//         System.out.print(" ");
//       }    
//     //inner loop -> star print
//       for (int j=1; j<=i; j++){
//         System.out.print("*");
//       }  
//         System.out.println();
//       }     
//     }
// }

// Print the pattern of stars in the form of rectangle (Inverted Half pyramid)-------------------------------------
// public class Fifthclass {
//     public static void main (String[]args){
//         int n = 4;
//     //outer loop 
//       for (int i=n; i>=1; i--){
//     //inner loop -> space print
//       for ( int j=1; j<i; j++){
//         System.out.print(" ");
//       }    
//     //inner loop -> star print
//       for (int j=0; j<=n-i; j++){
//         System.out.print("*");
//       }  
//         System.out.println();
//       }     
//     }
// }
// Print the pattern of Numbers ( inverted Half pyramid with number)------------------------------------------------------------
// public class Fifthclass {
    // public static void main (String[]args){
    //     int n = 5;
    // //outer loop
    //     for (int i=n; i>=1; i--){
    // //inner loop 
    //     for (int j=1; j<=i; j++){
    //         System.out.print(j+"");
    //     }  
    //         System.out.println();      
    //     }
    // }
    // Print the pattern of Numbers ( Floyad triangle)------------------------------------------------------------
    //     public static void main (String[]args){
    //     int n = 5;
    //     int number = 1;
    // //outer loop
    //     for (int i=1; i<=n; i++){
    // //inner loop 
    //     for (int j=1; j<=i; j++){
    //         System.out.print(number+"");
    //         number++;
    //     }  
    //         System.out.println();      
    //     }
    // }
// Print the pattern of Numbers ( 0-1 triangle)------------------------------------------------------------
        // public static void main (String[]args){
        // int n = 5;
        // for (int i=1; i<=n; i++){
        //     for (int j=1; j<=i; j++){
        //         if ((i+j) % 2 ==0){
        //             System.out.print(1 +" ");
        //         } else {
        //             System.out.print(0 + " ");
        //         }
        //         }
        //         System.out.println();
        //     }
        // }

        



     
