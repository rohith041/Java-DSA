package Leetcode;

import java.util.Arrays;

public class AverageofSalary {
    public static void main(String[] args) {
        int[] arr = {4000,2000,1000,3000};
        int avg = (int) average(arr);
        System.out.println(avg);

        
    }
    static double average(int[] salary) {

        int n = salary.length - 2;
        Arrays.sort(salary);

        int sum = 0;
        for(int i = 1; i < salary.length - 1; i++){
            sum += salary[i];
        }
        
        
        return (double)sum / n ;
    }
}
