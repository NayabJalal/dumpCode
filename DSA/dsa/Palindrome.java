package dsa;

public class Palindrome {
    public static void main(String[] args) {

        isPalin(3122);
    }
    public static void isPalin(int num){
        int res=0;
        int copy=num;
        while(num >0){
            int dig= num%10;
            res= res*10+dig;
            num=num/10;
        }
        System.out.println(res==copy);
    }
    public static void isDivisor(int num){
        
    }
}

