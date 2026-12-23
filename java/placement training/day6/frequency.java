//given array count frequency of values
//input:
//int[]a={1,2,2,3,1,2,4}
//output:
//1->2
//2->3
//3->1
//4->1
import java.util.HashMap;
import java.util.Scanner;

public class frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[]a=new int[n];
        for (int i = 0; i < n; i++) {
            a[i]=sc.nextInt();
        }
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x:a){
            map.put(x, map.getOrDefault(x, 0)+1);
        }
        for(int ch:map.keySet())
            System.out.println(ch+"->"+map.get(ch));
    }
}
