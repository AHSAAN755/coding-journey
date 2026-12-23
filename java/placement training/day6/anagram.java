
import java.util.HashMap;
import java.util.Scanner;

/*wap to check strings are anagram
hint:if both strings have same characters
i/p:silent
    listem
o/p:anagram */
public class anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();
        HashMap<Character,Integer>map=new HashMap<>();
        if(s1.length()!=s2.length()){
            System.out.println("Not Anagram");
            return;
        }
        for(char ch:s1.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char ch:s2.toCharArray()){
            if(!map.containsKey(ch)){
                System.out.println("Not Anagram");
                return;
            }
            map.put(ch,map.get(ch)-1);
            if(map.get(ch)==0)
                map.remove(ch);
        }
        System.out.println(map.isEmpty()?"Anagram":"Not Anagram");
    }
}
