import java.util.HashMap;
import java.util.Scanner;

public class unique {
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
        for(int ch:map.keySet()){
            if(map.get(ch)==1)
                System.out.println(ch+" ");
        }
    }
}
