package CollectionFramwork.comparable;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student> {
    int id;
    String name;
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int compareTo(Student s) {
        return this.id - s.id;
    }
}
public class Main {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(3,"John"));
        list.add(new Student(1,"Alex"));
        list.add(new Student(2,"Sam"));
        Collections.sort(list);
        for(Student s : list)
            System.out.println(s.id + " " + s.name);
    }
}