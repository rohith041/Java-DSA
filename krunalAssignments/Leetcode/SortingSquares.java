package Leetcode;

import java.util.Arrays;

public class SortingSquares {
    public static void main(String[] args) {
        int[] nums = {-4, -1, 0, 3, 10};
        sorted(nums);
        System.out.println(Arrays.toString(nums));
    }
    static int[] sorted(int nums[]){

        for(int i=0; i<nums.length ; i++){
            nums[i] *= nums[i];
        }
        Arrays.sort(nums); 
        return nums;
    }
}
