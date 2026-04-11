package oops.lambdaExp.ex1;

public class Main {
    public static void main(String[] args) {

        //WithOut LambdaExp-------->
//        Add obj = new Add() {
//            @Override
//            public int sum(int a, int b) {
//                return a+b;
//            }
//        };
//        System.out.println(obj.sum(5, 3));


        //With Lambda Exp---------->
        Add obj1 = ((a, b) -> a + b);
        System.out.println(obj1.sum(5,3));
    }
}
