package javadev;
import java.util.*;
public class Mapsss {
    public static void main(String[] args) {
        Map<String,Integer> students  = new Hashtable<>();// HashMap or HashTable(synchronized)
        students.put("Ab",99);
        students.put("Bc",79);
        students.put("Cd",83);
        students.put("De",10);
        students.put("Ef",02);
//        System.out.println(students);
//        System.out.println(students.get("De"));// to print specific keys value
//        students.put("Ab",100);// keys are unique, cannot be repeated but values can
//        System.out.println("The updated value is: "+ students);
        System.out.println(students.keySet());// to print key set
        for (String key : students.keySet()){ // for each(var name : coming from where i.e students.key-set)
            System.out.println(key + " : " + students.get(key));
        }
    }
}
