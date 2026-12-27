
package collections.comparable;

import java.util.*;

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student s) {
        return this.marks - s.marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

class ComparableExample {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("Rukku", 90));
        list.add(new Student("Kiran", 80));
        list.add(new Student("Naaz", 70));

        Collections.sort(list);
        System.out.println(list);
    }
}