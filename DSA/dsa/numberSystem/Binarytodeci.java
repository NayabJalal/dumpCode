package dsa.numberSystem;

public class Binarytodeci {
    public static void main(String[] args) {
        System.out.println(binarytodeci(1011));
    }
    static int binarytodeci(int  binaryNum){
        int resNum=0;
        int pow=0;
        while (binaryNum>0){
            int rem = binaryNum%10;
            binaryNum /=10;
            resNum += rem * Math.pow(2,pow);
            pow++;
        }
        return resNum;
    }
}
// binary to any base ----
// 2 ke jagah pe int base from user (any base)-----replace it2<->num