import java.util.Scanner;

public class fun {
     public static long fun(int n) {
        if(n<=4){
            System.out.println(n+" ");
        }
        fun(n+1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(fun(1));
    }
}
