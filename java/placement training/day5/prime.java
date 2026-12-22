//wap to primt prime numbers in a given range
//input:1 10
//op:2 3 5 7 
import java.util.Scanner;

public class prime {

    static boolean prime(int n) {
        int c=0;
        for (int i = 1; i <= n; i++) {
            if(n%i==0){
                c++;
            }
        }
        if(c==2)
            return true;
        else
            return false;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        for (int i = a; i <=b; i++) {
            if(prime(i))
                System.out.print(i+" ");
        }
    }
}
