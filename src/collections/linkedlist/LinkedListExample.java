package collections.linkedlist;
import java.util.LinkedList;
public class LinkedListExample {
    public static void main(String[] args){
        LinkedList<String> hy = new LinkedList<>();
            hy.add("kiran");
            hy.add("rukku");
            hy.add("nani");
            hy.addFirst("mani");
            hy.addLast("meow");
            hy.removeFirst();
            hy.removeLast();
            hy.add(1,"nadhira");
            System.out.println(hy);
            System.out.println(hy.getFirst());
            System.out.println(hy.getLast());
System.out.println("list " + hy.peek()); // first element no remove
        System.out.println("list " + hy.poll()); //first element remove it
        System.out.println(hy);
        }
    }

