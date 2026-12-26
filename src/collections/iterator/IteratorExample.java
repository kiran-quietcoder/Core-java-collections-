package collections.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class IteratorExample {
    public static void main(String[] args) {


        ArrayList<String> list = new ArrayList<>();
        list.add("Kiran");
        list.add("Rukku");
        list.add("Naaz");

        ListIterator<String> it = list.listIterator();
it.next();
it.next();
it.set("ruukkuu");
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);

            if (name.equals("Rukku")) {
                it.remove();
            }
        }

        System.out.println("--- Reverse ---");

        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }

        System.out.println(list);
            }
        }