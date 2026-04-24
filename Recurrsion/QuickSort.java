import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = { 5,0,4,32,1,6};
        sort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
    static  void sort(int[] nums , int low , int high){

        if(low >= high){
            return;
        }

        int s = low; 
        int e = high;
        int mid = s + (e - s) /2;
        int pivot = nums[mid];

       


            // the reason for below while loops is "if the nums are alredy sorted it will not sort again"
            while(nums[s]  < pivot){
                s++;
            }
            while(nums[e] > pivot){
                e--;
            }

            if(s <= e){
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;
                s++;
                e--;
            }

            // now the pivot is sorted , sort the other halves of arr

            sort(nums, low, e);
            sort(nums, s, high);
        
    }
    
}
