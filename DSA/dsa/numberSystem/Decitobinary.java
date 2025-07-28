package dsa.numberSystem;

public class Decitobinary {
    public static void main(String[] args) {
        System.out.println(decitobi(11)); // Output: 101
    }

    static int decitobi(int deciNum) {
        int resNum = 0;
        int pow = 0;
        while (deciNum > 0) {
            int rem = deciNum % 2;
            deciNum /= 2;
            resNum += rem * Math.pow(10, pow);
            pow++;
        }
        return resNum;
    }
}
// decimal to any base ----
// 2 ke jagah pe int base from user (any base)-----replace it2<->num