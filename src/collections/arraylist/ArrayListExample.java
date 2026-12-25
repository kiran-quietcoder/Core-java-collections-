package collections.arraylist;

import java.util.ArrayList;
import java.util.Collections;
public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> gob = new ArrayList<>();
        gob.add("kiran");
        gob.add("rukku");
        gob.add("charan");
        gob.add("vardhan");
        System.out.println("------array list -----" + gob);
        gob.set(1, "anand");
        gob.remove(0);
        System.out.println("After changes" + gob);
        System.out.println(" firstname " + gob.get(0)); // returns the value
        System.out.println("contains charan " + gob.contains("charan")); // return boolean value
        Collections.sort(gob);
        System.out.println("collection sort :" + gob);
        gob.sort(Collections.reverseOrder());
        System.out.println("reverse order " + gob);
        System.out.println("for each");
        System.out.println("size" + gob.size());
System.out.println("last index of charan" + gob.indexOf("charan"));
        System.out.println("for each loop");
for(String name : gob){
    System.out.println(name);
}
        System.out.println("for loop");
for(int i=0; i<gob.size(); i++){
    System.out.println(i + " " + gob.get(i));

}
    }
}

