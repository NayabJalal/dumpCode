package dsa.class1.q1;

import java.util.Scanner;

public class TwoSum {
            public static int[] twoSum(int[] nums, int target) {
                int[] arr = new int[2];
                for(int i = 0; i < nums.length; i++)
                {
                    for(int j = i+1; j < nums.length; j++)
                    {
                        if(nums[i] + nums[j] == target)
                        {
                            arr[0] = i;
                            arr[1] = j;
                        }
                    }
                }
                return arr;
            }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array :");
        int size = sc.nextInt();
        int nums[] = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.println("Enter element " + (i + 1) + " :");
            nums[i] = sc.nextInt();
        }
        System.out.println("Enter the target");
        int target = sc.nextInt();
        int result[]= twoSum(nums,target);
        if(result.length==2){
            System.out.println("Indices "+ result[0] + " and " +result[1]);
        }
        else {
            System.out.println("not found!!!!!!!!!");
        }
        sc.close();
    }

}
