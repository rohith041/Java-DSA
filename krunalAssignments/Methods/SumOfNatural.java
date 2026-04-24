package Methods;

import java.util.Scanner;

public class SumOfNatural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        System.out.println(sum(n));
        sc.close();

    }
    static int sum(int n){
        int sum =( (n *( n + 1)) / 2);
        return sum;
    }
}
