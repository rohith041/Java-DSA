package Own;


public class ThirdLargest {
    public static void main(String[] args) {
        //int[] arr = { 6,9,4,3,1,4,6,1,4,28,6,5,6};
        //int[] arr = { 6,9,45};
        int[] arr = { 6,9};
        //int[] arr = { 6};
        int result = largest(arr);
        System.out.println(result);
    }
    static int largest(int[] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length -i - 1; j++){
                if(arr[j] < arr[j+1]){
                    swap(arr, j , j+1);
                }
            }
        }
        if (arr.length < 3) {
            return arr[arr.length -1];
        }
        return arr[2];
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
