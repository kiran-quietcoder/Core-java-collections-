package collections.Maps;
import java.util.*;
public class HashMapExamples {

        public static void main(String[] args) {

            HashMap<String, Integer> map = new HashMap<>(); //hashmap didnt take the duplicate vales

            map.put("Kiran", 90);
            map.put("Naaz", 85);
            map.put("Rukku", 88);
            map.put("Kiran", 95);

            System.out.println(map);
            System.out.println(map.size());
           System.out.println(map.get("Kiran"));
            System.out.println(map.containsKey("Naaz"));
            System.out.println(map.containsValue(88));

            map.remove("Rukku");
            System.out.println(map);

           System.out.println(map.keySet());
           System.out.println(map.values());
          System.out.println(map.entrySet());
          for(Integer value : map.values()){
System.out.println(value);



          }
        }
    }

