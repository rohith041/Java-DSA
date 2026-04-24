package Methods;

import java.util.Scanner;

public class MultiOfTwo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the 2 numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("The product of nums is : " + mul(a, b));
        sc.close();

    }
        
    static int mul(int a, int b){
        int mul = a*b;
        return mul; 
    }
}

