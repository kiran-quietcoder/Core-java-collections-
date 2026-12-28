package collections.comparator;

import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

class MarksComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.marks - s2.marks;
    }
}
 class ComparatorExample {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("Rukku", 90));
        list.add(new Student("Kiran", 80));
        list.add(new Student("Naaz", 70));

        Collections.sort(list, new NameComparator());//arrange the names in sorting order
        System.out.println("By name: " + list);

        Collections.sort(list, new MarksComparator());//arrange the amrks in sorting order
        System.out.println("By marks: " + list);
    }
}