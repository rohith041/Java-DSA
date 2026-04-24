package Leetcode;

import java.util.Arrays;

public class ArithmaticProgression {
   public static void main(String[] args) {
    int[] arr = {1, 5, 6, 4, 2};
    boolean ans = isProgression(arr);
    System.out.println(ans);
   }
   static boolean isProgression(int[] arr){

    Arrays.sort(arr);
    int d = arr[1] - arr[0];

    for(int i = 2; i<arr.length; i++){
        if(arr[i] - arr[i-1] != d){
            return false;
        }
    }
    return true;
   }
}
