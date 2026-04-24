package BasicAndIntermidiate;
import java.util.Scanner;

public class Rhombus {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // System.out.println("Enter Diagonal-1 Length : ");
        // int d1 = sc.nextInt();
        // System.out.println("Enter Diagonal-2 Length : ");
        // int d2 = sc.nextInt();

        // int area = (d1*d2)/2;
        // System.out.println("Area = " + area);

        //if sides are known

        System.out.print("Enter the lenth of the side of Rhombus : ");
        int side = sc.nextInt();
        System.out.print("Enter the angle between two sides : ");
        double ang = sc.nextDouble();

        double rad = Math.toRadians(ang);

        double area = (side*side) * (Math.sin(rad));
        System.out.println("Area = " + area);
    }
}
