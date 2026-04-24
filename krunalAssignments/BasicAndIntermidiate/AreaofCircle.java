package BasicAndIntermidiate;
import java.util.Scanner;

public class AreaofCircle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        double pi = 3.14;
        System.out.println("enter the radius of circle");
        double r = sc.nextDouble();

        Double Area= (pi * r*r);
        System.out.println("Area of circle is " + Area);

    }
}
