package javadev;

import java.lang.Override;
import java.util.*;
class Studentss {//implements Comparable<Studentss>{// power to compare object to itself
    int age;
    String name;

    public Studentss(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Studentss{" +"age=" + age +", name='" + name + '\'' +'}';
    }

//    @Override
//    public int compareTo(Studentss that) {
//        if (this.age> that.age){
//            return 1;
//        }
//        else
//            return -1;
//    }
}
public class Comparablee {
    public static void main(String[] args) {

        Comparator<Studentss> coms = (i, j) -> i.age>j.age ? 1 : -1;// which logic u want to use the use comparator
//        Comparator<Student> obj = new Comparator<Student>() {
//            @Override
//            public int compare(Student i, Student j) {
//                if(i.age>j.age)// to sort acc to age
//                    return 1;
//                else
//                    return -1;
//            }
//        };

        List<Studentss> studs = new ArrayList<>();
        studs.add(new Studentss(21,"Nayab"));
        studs.add(new Studentss(23,"XYZ"));
        studs.add(new Studentss(26,"ABC"));
        studs.add(new Studentss(25,"HEllO"));


//        System.out.println(nums);

       Collections.sort(studs,coms);
        for (Studentss s : studs){
        System.out.println(s);}
    }
}
