package ArrayAndArrayList;

import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);



        // arrays with string

        // int[] arr = new int[5];

        // for(int i=  0; i < arr.length; i++){
        //     arr[i] = sc.nextInt();
        // }

        // for(int i=  0; i < arr.length; i++){
        //     System.out.println(arr[i]);
        // }

        // (or)

        // for(int i : arr){
        //     System.out.print(i + " ");
        // }

        // (or)

        //System.out.println(Arrays.toString(arr));
        

        // arrays with objects

        
        String[] str = new String[5];
        for(int i = 0 ; i < str.length; i++){
            str[i] = sc.next();
        }
        System.out.println(Arrays.toString(str));

    }
}
