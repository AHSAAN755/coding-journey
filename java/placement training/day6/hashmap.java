import java.util.HashMap;
public class hashmap {
    public static void main(String[] args) {
        HashMap<Integer,String> map =new HashMap<>();
        //to add pairs to hashmap we have put
        map.put(18,"Virat");
        map.put(45,"Rohit");
        map.put(7,"Dhoni");
        System.out.println(map);
        //to update
        map.put(18,"Maxwell");
        System.out.println(map);
        //to remove
        map.remove(18);
        System.out.println(map);
        if(map.containsKey(7))
            System.out.println("Dhoni is present");
        //to see all keys
        System.out.println(map.keySet());
        //to get value using key
        System.out.println(map.get(45));
        System.out.println(map.get(32));//null
        System.out.println(map.getOrDefault(32,"Unknown"));
        //to check empty or not
        System.out.println(map.isEmpty());
        //all values of HashMap
        System.out.println(map.values());
        map.put(17,"ABD");
        for(int x:map.keySet()){
            System.out.println(x+"->"+map.get(x));
            
        }
    }
}
