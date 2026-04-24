package Methods;

import java.util.Scanner;

public class Factrorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        System.out.println("factorial of " + n + " is " + factorial(n));
        sc.close();

    }
    static int factorial(int num){
        int fact = 1;
        if(num == 0 || num == 1){
            return fact;
        }
        for(int i=num; i>=1; i--){
            fact *=i;
        }
        return fact;
    }
}
