package BasicAndIntermidiate;
import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the original price of the Product : ");
        double orgp = sc.nextDouble();

        System.out.print("Enter discount percentage : ");
        double dper = sc.nextDouble();

        double damount = ( dper * orgp) / 100 ;
        double famount = (orgp - damount);

        System.out.println("Discount amount = " + damount);
        System.out.println("Final amount after discount = " + famount);
    }
}
