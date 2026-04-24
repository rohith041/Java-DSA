package BasicAndIntermidiate;
import java.util.Scanner;


public class AreaofTriangle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the height of the triangle in meters :");
        int h = sc.nextInt();
        System.out.print("Enter the breadth of the triangle in meters :");
        int b = sc.nextInt();

        int area = (b*h)/2;
        System.out.println("The area is " + area + "m²");

    }
}