
import java.util.Scanner;

// wap to calc electricity bill based on no of unit consumed by the customer
/*the electricity charges are
units               cost per unit
0-100               3
101-150             5
151-200             10
above 200           20
*/
public class electrictyBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int units=sc.nextInt();
        int cost;
        if(units<=100)
            cost=units*3;
        else if(units<=150)
            cost=100*3+(units-100)*5;
        else if(units<=200)
            cost=100*3+50*5+(units-150)*10;
        else
            cost=100*3+50*5+50*10+(units-200)*20;
        System.out.println("elecricity bill="+cost);
        sc.close();
    }
}
