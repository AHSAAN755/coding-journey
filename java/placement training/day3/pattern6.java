/*
n=4
1 8 9 16
2 7 10 15
3 6 11 14
4 5 12 13
n=3
1 6 7
2 5 8
3 6 9
*/
import java.util.Scanner;

public class pattern6 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(j%2==0)
                    System.out.print( n*j+i+1+" ");
                else
                    System.out.print( n*j+n-i+" ");
            }
            System.out.println(" ");
        }
    }
}
