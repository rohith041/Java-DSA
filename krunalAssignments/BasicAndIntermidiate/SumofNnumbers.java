package BasicAndIntermidiate;
import java.util.Scanner;

public class SumofNnumbers {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of numbers you what to enter : ");
        int n = sc.nextInt();

        int sum = (n * (n+1) / 2);

        System.out.println("sum of " + n + " numbers is = " + sum);

        
    }
}
