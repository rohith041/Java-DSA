package Leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Intercection {
    public static void main(String[] args) {
        int[] num1 = {4,9,5};
        int[] num2 = {9 ,4 ,9 ,8 ,4};
        int[] arr = intercection(num1, num2);
        System.out.println(Arrays.toString(arr));
    }
    static int[] intercection(int[] num1, int[] num2){
        List<Integer> ans = new ArrayList<>();
        
        for(int i=0; i<num1.length; i++){
            for(int j=0; j<num2.length; j++){
                if(num1[i] == num2[j]){
                    if(!ans.contains(num1[i])){
                         ans.add(num1[i]);
                    }
                }
            }
        }
        int[] arr = new int[ans.size()];
        for(int i = 0; i< ans.size(); i++){
            arr[i] = ans.get(i);
        }
        return arr;
    }
}
