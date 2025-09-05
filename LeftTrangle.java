import java.util.*;
public class LeftTrangle{
    public static void main(String arhs[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    for(int i = 1;i<=n;i++){
        for(int j = 1;j<=n;j++){
            if(i + j > n ){
                System.out.print("* ");
            }
            else{
                System.out.print("  ");
            }
        }
        System.out.println();
    }
}
}