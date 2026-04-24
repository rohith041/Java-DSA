package Searching;

public class Linear {
    public static void main(String[] args) {
        int[] arr = {1,5,15,65,95,85,59,93};
        int target = 95;

        int ans = search(arr, target);
        System.out.println(ans);
        
    }
    static int search(int[] arr , int target){
        if(arr.length == 0){
            return -1;
        }
        for(int i=0; i<arr.length; i++){
            int element =arr[i];
            if(element == target){
                return i;
            }
        }
        return -1;
         
    }
}
