package CollectionFramwork.comparator;
import java.util.*;
class Student {
    int id;
    String name;
    Student(int id, String name){
        this.id=id;
        this.name=name;
    }
}
class NameComparator implements Comparator<Student>{
    public int compare(Student s1, Student s2){
        return s1.name.compareTo(s2.name);
//        return s1.id - s2.id;
    }
}
public class Main {
    public static void main(String[] args) {
//        List<Integer> list1 = Arrays.asList(5,1,8,3);
//        list1.sort((a,b) -> a - b);
//        System.out.println(list1);
//
        List<Student> list = new ArrayList<>();
        list.add(new Student(3,"John"));
        list.add(new Student(1,"Alex"));
        list.add(new Student(2,"Sam"));
        Collections.sort(list,new NameComparator());
        for(Student s:list)
            System.out.println(s.id+" "+s.name);

    }

}