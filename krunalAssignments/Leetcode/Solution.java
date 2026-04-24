package Leetcode;

import java.util.ArrayList;

public class Solution {
    public static void main(String[] args) {
        int[] arr = {1 , 2 , 2 ,3 ,5 ,2};
        int n = 2;
        System.out.println(removeElement(arr, n));
    }
    
    static int removeElement(int[] nums, int val) {

        ArrayList<Integer> l = new ArrayList<>();
        for ( int num : nums) {
            if(num != val){
                l.add(num);
            }
        }
        int arr [] = new int[l.size()];
        for(int i = 0; i < l.size(); i++){
            arr[i] = l.get(i);
        }
        return l.size() ;

        
    }
}
