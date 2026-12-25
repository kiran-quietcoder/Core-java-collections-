package collections.hashset;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args){
        HashSet<String> joe = new HashSet<>();
        joe.add("rukku");
        joe.add("kiran");
        joe.add("charan");
        joe.add("vardhan");
        joe.add("charan");//set doesnt take the duplicate values
        System.out.println(joe);
        System.out.println(joe.size());
        System.out.println(joe.contains("charan"));
        joe.remove("charan");
        System.out.println(joe);
    }
}
