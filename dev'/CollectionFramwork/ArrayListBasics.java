package CollectionFramwork;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListBasics {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(80);
        list.add(2,50); //index , Add int
        list.remove(1);
        System.out.println(list.get(1));
        System.out.println(list.contains(80));
        System.out.println(list.contains(5));


        List<Integer> list1 = new ArrayList<>();
        System.out.println(list1.getClass().getName());

        List<String> list2 = Arrays.asList("Monday" ,"Tuesday");
        System.out.println(list2.getClass().getName());
        //list2.add("Wednesday"); //exception ho jaiga...
        list2.set(1,"Wednesday");
        System.out.println(list2.get(1));

        String[] arr =  {"Apple" , "Orange" , "Banana"};
        List<String> arr1 = Arrays.asList(arr);
        System.out.println(list1.getClass().getName());
    }
}
