import java.util.HashMap;
import java.util.Scanner;

public class compare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]a={1,2,3,4,6};
        int[]b={3,4,5,6};
        HashMap<Integer,Boolean>map=new HashMap<>();
        for (int x:a) {
            map.put(x,true);
        }
        for(int x:b){
            if(map.containsKey(x)){
                System.out.print(x+" ");
                map.remove(x);
            }
        }
    }
}
