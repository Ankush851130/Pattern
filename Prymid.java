import java.util.*;
public class Prymid{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nst = n-1,nsp = 1;
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=nst;j++){
                System.out.print("  ");
            }
            for(int j = 1;j<=nsp;j++){
                System.out.print("* ");
                
            }
            nst--;
            nsp += 2;
            System.out.println();
        }
    }
}