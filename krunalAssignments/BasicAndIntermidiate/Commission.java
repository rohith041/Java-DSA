package BasicAndIntermidiate;
import java.util.Scanner;

public class Commission {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sales total amount");
        int tamount = sc.nextInt();

        System.out.println("Enter commission percentage");
        int cper = sc.nextInt();

        double camount = (cper * tamount)/100;
        
        System.out.println("The commission amount is " + camount);
    }
}
