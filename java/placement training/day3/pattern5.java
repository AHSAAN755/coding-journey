/*
n=4
13 14 15 16
9 10 11 12
5 6 7 8
1 2 3 4 */
import java.util.Scanner;

public class pattern5 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = n-1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                System.out.print(n*i+1+j+" ");
            }
            System.out.println(" ");
        }
    }
}
