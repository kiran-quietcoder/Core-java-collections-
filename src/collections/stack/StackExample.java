package collections.stack;
import java.util.Collections;
import java.util.Stack;
public class StackExample {
    public static void main(String[]args){
        Stack<String> s = new Stack<>();
        s.add("prasad");
        s.add("rukku");
        s.add("taby");
        s.add("kiran");
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s);
        System.out.println(s.contains("rukku"));
        s.push("priya");
        System.out.println(s);
        Collections.sort(s);
         System.out.println(s);
        System.out.println(s.search("kiran"));
        System.out.println(s.empty());
    }
}
