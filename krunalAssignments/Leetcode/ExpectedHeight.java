package Leetcode;

import java.util.Arrays;

public class ExpectedHeight {
    public static void main(String[] args) {
        int[] arr = {1,1,4,2,1,3};
        int result = height(arr);
        System.out.println(result);
    }
    static int height(int[] height){
        int count =0;
        int[] expected = new int[height.length];

        for(int i=0; i<height.length; i++){
            expected[i] = height[i];
        }
        Arrays.sort(expected);
         for(int i=0; i<height.length; i++){
            if(height[i] != expected[i]){
                count++;
            }
        }
        return count;
    }
}
