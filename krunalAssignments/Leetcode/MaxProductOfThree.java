package Leetcode;

public class MaxProductOfThree {
    public static void main(String[] args) {
        int[] arr = { -1, -2 ,-3 ,-4 ,-5 ,-6};
        int result = maximumProduct(arr);
        System.out.println(result);
    }
    static int maximumProduct(int[] nums) {

        int n = nums.length;
        sort(nums);

        int max1 = nums[n-1] * nums[n-2] * nums[n-3];
        int max2 = nums[0] * nums[1] * nums[2];

        int ans  = Math.max(max1, max2);
        return ans;
    }
    static int[] sort(int[] arr){
        boolean swapped ;
            
        for(int i=0; i<arr.length; i++){
            swapped = false;
            for(int j=1; j<arr.length-i; j++){             // or for(int j=1; j<=arr.length-i-1; j++){
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                   }
                }
                if(!swapped){
                    break;  
                }
            }
        return arr;
    }    
}

