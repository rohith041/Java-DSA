package BasicAndIntermidiate;
import java.util.Scanner;

public class AreaofRectangle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the width of Rectangle in meters : ");
        int w = sc.nextInt();
        System.out.println("Enter the length of Rectangle in meters : ");
        int l = sc.nextInt();

        int area  = w*l;
        System.out.println("the area of Rectangle is " + area + "m²");
    }
}
