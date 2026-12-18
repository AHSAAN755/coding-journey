import java.util.Scanner;
public class area_scanner{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r=sc.nextInt();
        double area= (22/7.0)*r*r;
        System.out.println(area);
        sc.close();
    }
}