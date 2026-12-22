
import java.util.Scanner;

/*
n=4
1 1 1 1
3 3 3 3
5 5 5 5
7 7 7 7
n=3
1 1 1
3 3 3
5 5 5
*/
public class patter2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(2*i+1+" ");
            }
            System.out.println("");
        }
    }
}
