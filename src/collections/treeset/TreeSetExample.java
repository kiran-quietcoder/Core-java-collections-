package collections.treeset;
import java.util.TreeSet;
public class TreeSetExample {
    public static void main(String[] args){
        TreeSet<String> meh = new TreeSet<>();
        meh.add("rukku");
        meh.add("kiran");
        meh.add("raju");
        meh.add("naaz");
        meh.add("anusha");// tree set set elements in sorting order
        System.out.println(meh);
        System.out.println(meh.size());
        System.out.println(meh.first());
        System.out.println(meh.higher("naaz")); // higher means it will return next name after that
        System.out.println(meh.lower("rukku"));
        System.out.println(meh.pollFirst());
        System.out.println(meh.pollLast());
        System.out.println(meh.ceiling("n")); // it will return the same alphabet name or next alphabet
        System.out.println(meh.floor("a")); //it will return the same alphabet name or before alphabet
        System.out.println(meh.descendingSet()); // it wil return the value in descending order
    }
}
