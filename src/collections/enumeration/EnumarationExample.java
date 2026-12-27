package collections.enumeration;

import java.util.*;

class EnumerationExample {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();
        v.add("Kiran");
        v.add("Rukku");
        v.add("Naaz");

        Enumeration<String> e = v.elements();

        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }
    }
}