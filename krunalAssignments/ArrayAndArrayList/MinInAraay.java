package ArrayAndArrayList;

// import java.util.Scanner;

public class MinInAraay {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5,6,7,8,9,-10};

        // for(int i=0; i<arr.length; i++){
        //     arr[i] = sc.nextInt();
        // }

        System.out.println(min(arr));
        System.out.println(max(arr));
    }
    static int min(int[] arr){
        int ans = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i] < ans){
                ans = arr[i];
            }
        }
        return ans;
    }
    static int max(int[] arr){
        int maxi = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i] > maxi){
                maxi = arr[i];
            }
        }
        return maxi;
    }
}
