package collections.Deque.Deque;
import java.util.ArrayDeque;
import java.util.Deque;
public class example {
    public static void main(String[]args){
        Deque<String> iq = new ArrayDeque<>();
        iq.addFirst("rukku");
        iq.addLast("kiran");
        iq.add("naaz");
        System.out.println(iq);
        System.out.println(iq.peekFirst());
        System.out.println(iq);
        System.out.println(iq.pollFirst());
        System.out.println(iq);
    }
}
