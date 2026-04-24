package Leetcode;

public class MaxProduct {
    public static void main(String[] args) {
        int[] num = {3,4,5,2};
        int result = max(num);
        System.out.println(result);
    }
    static int max(int[] nums){
        int max1 = 0;
        int max2 = 0;

        for(int num : nums){
            if(num > max1){
                max2 = max1;
                max1 = num;
            }
            else if(num > max2){
                max2 = num;
            }
        }
        return (max1 - 1) * (max2 - 1);
    }
}
