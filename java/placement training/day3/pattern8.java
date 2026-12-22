/*
n=4
A A A A
B B B B
C C C C
D D D
n=3
A A A
B B B
C C C
*/
import java.util.Scanner;

public class pattern8 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                    System.out.print((char)(65+i%26)+" ");
            }
            System.out.println(" ");
        }
    }
}
