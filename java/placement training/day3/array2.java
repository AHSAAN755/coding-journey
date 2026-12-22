
import java.util.Scanner;

//wap to find min element of array
public class array2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for (int i = 0; i < n; i++) {
            a[i]=sc.nextInt();
        }
        int min=a[0];
        for (int i = 1; i < n; i++) {
            if(a[i]<min)
                min=a[i];
        }
        System.out.println(min);
    }
}
