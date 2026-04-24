package BasicAndIntermidiate;

import java.util.Scanner;

public class Operators {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 2 nums : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(Math.max(a, b));

        System.out.println("Enter operator :");
        String oper = sc.next();

        if (oper.equals("+")) System.out.println(a+b);
        else if (oper.equals("-")) System.out.println(a-b);
        else if (oper.equals("*")) System.out.println(a*b);
        else if (oper.equals("/")) System.out.println(a/b);
        else System.out.println(" invalid operator !");
    }
}