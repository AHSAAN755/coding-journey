
import java.util.Scanner;

//wap to calc sum of array elements
public class program {
    public static void main(String[] args) {
        int sum=0;
        Scanner sc=new Scanner()
        int size=sc.nextInt();
        int[] a=new int[size];
        for (int i = 0; i < size; i++) {
            a[i]=sc.nextInt();
        }
        for (int i = 0; i < size; i++) {
            sum+=a[i];
        }
    }
}