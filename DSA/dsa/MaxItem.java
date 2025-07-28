package dsa;

public class MaxItem {
    public static void main(String[] args) {
        int [] arr= {3,15,1,9,2};
        System.out.println(max(arr));
        System.out.println(inRange(arr,2,3));
    }
    static int max(int [] arr){
        int max= arr[0];// if the array is empty then--
        if (arr.length==0){
            return -1;}                                 //int max = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length ; i++) {
            if (max<arr[i]) {
                max=arr[i];
            }
        }
        return max;
    }
    // Edge Cases---------



    static int inRange(int[] arr ,int start,int end){

        if (start>end){
            return -1;}
        if(arr==null){
            return -1;}




        int max= arr[start];
        for (int i= start; i<=end;i++)
        {
            if ( arr[i] > max) {
                max=arr[i];
            }
        }
        return max;
    }

}
