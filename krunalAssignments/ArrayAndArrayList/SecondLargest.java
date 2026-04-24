package ArrayAndArrayList;

public class SecondLargest {
    public static void main(String[] args) {
        int[]  arr = {1,2,34,545,58,96,45,54};
        int ans = secLar(arr);
        System.out.println(ans);
    }
    static int secLar(int[] arr){
        int max = arr[0];
        for(int i = 0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            } 
        }
        return max;
    }
}
