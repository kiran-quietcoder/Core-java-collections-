package collections.hashmap;
import java.util.HashMap;
public class HashMapExample {
    public static void main(String[] args){
        HashMap<Integer , String> pow = new HashMap<>();
        pow.put(1,"rukku");
        pow.put(2,"kiran");
        pow.put(3,"anusha");
        System.out.println(pow);
        System.out.println(pow.get(2));
        System.out.println(pow.containsKey(0));//it returns the boolean value
        System.out.println(pow.containsValue("rukku"));
        System.out.println(pow.size());
        pow.remove(2);
        System.out.println(pow);
        for(Integer wow : pow.keySet()){
            System.out.println(wow + " " + pow.get(wow));
        }
    }
}
