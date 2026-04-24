package Methods;

import java.util.Scanner;

public class PrimeBetween {
    public static void main(String[] args) {

        Scanner sc  = new Scanner(System.in);
        
        System.out.println("Enter 2 numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        printPrimes(a, b);
        sc.close();

    }
    static void printPrimes(int start, int end) {
    for (int i = start; i <= end; i++) {
        if (isPrime(i)) {
            System.out.print(i + " ");
        }
    }
}

static boolean isPrime(int n) {
    if (n <= 1) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}

}
