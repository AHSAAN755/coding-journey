import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        sc.nextLine();
        String name=sc.nextLine();
        System.out.println(a);  
        System.out.println(name);  
        sc.close();
    }
}
