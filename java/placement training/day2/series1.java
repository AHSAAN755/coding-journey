//wap 
//input=2 4
//output=2+22+222+2222
import java.util.Scanner;

public class series1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int n=a;
        int b=sc.nextInt();
        for(int i=1;i<=b;i++){
                System.out.print(a+"+");
                a=a*10+n;
            }
    }
}