package BasicAndIntermidiate;
import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the base value : ");
        double b = sc.nextDouble();

        System.out.print("Enter the value of power :");
        double p = sc.nextDouble();

        double result = Math.pow(b , p);

        System.out.println(result);
    }
}
