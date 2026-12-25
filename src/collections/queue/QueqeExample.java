package collections.queue;//queue is a interface
import java.util.*;
public class QueqeExample {
public static void main(String[]args){
    Queue<String> q = new LinkedList<>();
    q.add("rukku");
    q.add("kiran");
    q.add("taby");
    System.out.println(q.peek()); // only see no remove
    System.out.println(q.poll());//remove
    System.out.println(q);
}
}
