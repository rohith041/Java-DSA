package BasicAndIntermidiate;
import java.util.Scanner;

public class CirclePerimeter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double pi = 3.14;

        System.out.print("Enter the radius: ");
        int rad = sc.nextInt();

        double perimeter = 2 * pi * rad;
        System.out.println("Perimeter = " + perimeter);
    }
}
