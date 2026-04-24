package BasicAndIntermidiate;
import java.util.Scanner;

public class EquilateralTriangle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the side of triangle");
        int side = sc.nextInt();

        double con = Math.sqrt(3)/4;

        double area = (side*side) * con;

        System.out.println("Area = " + area);
    }
}
