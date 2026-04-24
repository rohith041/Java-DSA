package Searching;

public class Occurence {
    public static void main(String[] args) {
    
    }
    static int occurence(int[] arr, int targetstart){
    int start = 0 ;
    int end = arr.length -1;

    while(start <=end){
        int mid =( start + ((end - start )/ 2));

            if(targetstart == mid){
                return mid;
            }
            else if(targetstart < mid){
                end = mid -1;
            }
            else {
                start = mid + 1;
            }
        }
    return end;
    } 
}
