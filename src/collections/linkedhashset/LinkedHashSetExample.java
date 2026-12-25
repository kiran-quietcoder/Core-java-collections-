package collections.linkedhashset;
import java.util.LinkedHashSet;
public class LinkedHashSetExample {
    public static void main(String[] args){
        LinkedHashSet<String> pew = new LinkedHashSet<>();
        pew.add("rukku");
        pew.add("kiran");
        pew.add("ram");
        pew.add("krishna");
        pew.add("anushaa");
        System.out.println(pew);
        System.out.println(pew.size());
        System.out.println(pew.contains("rukku"));
    }
}
