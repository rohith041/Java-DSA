package Sortings;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {-55,-6,5,65,45,594,235,1,0};
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr, int first , int last){
        
        int temp = arr[first];
        arr[first] = arr[last] ;
        arr[last] = temp;

    }
    
    static int maxIndex(int arr[] , int start , int end){
        int max = start;

        for(int i = start ; i<=end ; i++){
            if (arr[max] < arr[i]) {
                max = i;
            } 
        }
        return max;
    }
    static void selection(int[] arr){
        for(int i=0; i<arr.length;i++){
            int last = arr.length - i -1;
            int maxIndex = maxIndex(arr, 0, last);
            swap(arr, maxIndex, last);
        }
    }
}
