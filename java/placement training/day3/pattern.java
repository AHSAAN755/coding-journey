/*
n=4
1 2 3 4
8 7 6 5
9 10 11 12
16 15 14 13
n=3
1 2 3
6 5 4
7 8 9
*/
import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(i%2==0)
                    System.out.print( n*i+j+1+" ");
                    else
                System.out.print( n*i+n-j+" ");
            }
            System.out.println(" ");
        }
    }
}
