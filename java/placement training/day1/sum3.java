//wap to calc sum of 3 digit no
import java.util.Scanner;

public class sum3 {
    public static void main(String[] args) {
        int sum=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        while(n>0){
            int r=n%10;
            sum= sum+r;
            n=n/10;
        }
        System.out.println("SOD="+sum);
        sc.close();
    }
}
