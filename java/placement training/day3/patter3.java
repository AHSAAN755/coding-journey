/*
n=4
1 2 3 4
3 4 5 6
5 6 7 8
7 8 9 10
n=3
1 2 3
3 4 5
5 6 7 */
import java.util.Scanner;

public class patter3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(2*i+1+j +" ");
            }
            System.out.println(" ");
        }
    }
}
