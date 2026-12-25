package collections.priorityqueue;
import java.util.PriorityQueue;
public class PriorityQueueExample {
    public static void main(String[]args){
        PriorityQueue<String> jum = new PriorityQueue<>();
        jum.add("kiran");
        jum.add("rukku");
        jum.add("taby");
        System.out.println(jum);
        System.out.println(jum.peek());
        System.out.println(jum);
        System.out.println(jum.poll());
        System.out.println(jum);
        System.out.println(jum.contains("rukku"));
    }
}
