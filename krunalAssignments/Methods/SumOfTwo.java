package Methods;

import java.util.Scanner;

public class SumOfTwo {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the 2 numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("The sum of nums is : " + sum(a, b));
        sc.close();

        
    }
    static int sum(int a, int b){
        int sum = a+b;
        return sum;
    }
}
