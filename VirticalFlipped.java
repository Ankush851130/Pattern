import java.util.*;
// public class VirticalFlipped {
//     public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
    
//     for(int i = 1;i<=n;i++){
//         for(int j =1;j<=n-i;j++){
//             System.out.print("  ");
//         }
//         int a = 1;
//         for(int j = 1;j<=i;j++){
//             System.out.print(a + " ");
//            a++;
//         }
//         System.out.println();
//     }
    

//     }
// } 

public class VirticalFlipped {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    
    for(int i = 1;i<=n;i++){
        int a = 1;
        for(int j =1;j<=n-i;j++){
            System.out.print("  ");
        }
    
        for(int j = 1;j<=i;j++){
            System.out.print((char) + (a + 64) + " ");
           a++;
        }
        System.out.println();
    }
    

    }
} 