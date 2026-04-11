package javadev;

interface HEH{
    int add(int i , int j);//java automatically puts public and abstract here
}


public class LamdaExp {
    public static void main(String[] args) {
//        A obj = new A() {
//            @Override
//            public int add(int i, int j) {
//                return i+j;
//            }
//        }; only works with a functional interface
        HEH obj = (i, j)  -> i+j;


        int result = obj.add(5,6);
        System.out.print(result);
    }
}
