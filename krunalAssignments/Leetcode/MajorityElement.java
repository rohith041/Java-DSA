package Leetcode;


public class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {1 , 1 ,1 ,5,5,5,2,2,2,2,2};
        int result = majorityElement(arr);
        System.out.println(result); 

    }
    static int majorityElement(int[] nums) {
        sort(nums);
        return nums[nums.length / 2];
    }
    static int[] sort(int[] arr){
        for(int i = 0; i< arr.length; i++){
            for(int j=0; j<arr.length - i -1; j++){
                if(arr[j] >  arr[j+1]){
                    swap(arr , j , j+1);
                }
            }
        }
        return arr;
    }
     static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    } 
}
