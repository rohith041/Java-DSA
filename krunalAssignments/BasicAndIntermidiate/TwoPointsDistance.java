package BasicAndIntermidiate;
import java.util.Scanner;

public class TwoPointsDistance {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter points x1 and x2");
        double x1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        
        System.out.println("Enter points y1 and y2");
        double y1 = sc.nextDouble();
        double y2 = sc.nextDouble();

        double distance = Math.sqrt(Math.pow((x2 - x1) , 2) + Math.pow((y2 - y1) , 2));

        System.out.println("Distance between two points = " + distance);
    }
}
