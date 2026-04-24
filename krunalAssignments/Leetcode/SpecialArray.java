package Leetcode;


public class SpecialArray {
    public static void main(String[] args) {
        int[] arr = {0,4,3,0,4};
        int ans = special(arr);
        System.out.println(ans);
    }
    static int special(int[] nums){
        int n = nums.length;
        for(int x=0; x<=n; x++){
            int count = 0;
            for(int num : nums){
                if(num >= x){
                    count++;
                }
            } 
            if(count == x){
                return x;
            }
        }
        return -1; 
    }
}
