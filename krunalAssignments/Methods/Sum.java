package Methods;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        sum();
    }

    static void sum(){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter number 1 : ");
    int n1 = sc.nextInt();
    System.out.println("Enter number 2 : ");
    int n2 = sc.nextInt();

    int sum = n1+n2;

    System.out.println("The sum is = " + sum);
    sc.close();

    
    }

}
