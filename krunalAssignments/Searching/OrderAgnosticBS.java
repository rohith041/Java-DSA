package Searching;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,9,9};
        int[] arr1 = {9,8,7,6,5,4,3,2,1};

        int target = 6;
        int target1 = 6;
        int ans = orderAgnosticBS(arr, target);
        int ans1 = orderAgnosticBS(arr1, target1);

        System.out.println(ans);
        System.out.println(ans1);

    }
    static int orderAgnosticBS(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        boolean isAgs = arr[start] <= arr[end];

        while(start <= end){
            int mid = (start + ((end - start)/2));

            if(target == arr[mid]){
                return mid;
            }
            if(isAgs == true){
                if(target < arr[mid]){
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }
            else{
                if(target <arr[mid]){
                    start = mid + 1;
                }
                else{
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}
