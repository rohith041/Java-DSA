package Methods;

import java.util.Scanner;

public class CircumArea {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of circle : ");
        double rad = sc.nextDouble();

        System.out.println(circum(rad));

        System.out.println(Area(rad));
sc.close();

        
    }
    static double circum(double rad){
        
        double circumference = 2 * Math.PI * rad ;
        return circumference;

    }
    static double Area(double rad){
        
        double Circle = (Math.PI * (rad*rad));
        return Circle;

    }
}
