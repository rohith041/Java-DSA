package BasicAndIntermidiate;
import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal amount : ");
        int pamt = sc.nextInt();

        System.out.print("Enter Rate of interest : ");
        double interest = sc.nextDouble();

        System.out.print("Enter the time period : ");
        double time  = sc.nextDouble();

        System.out.print("Enter no.of times interest applieed in a year : ");
        // int n = sc.nextInt();

        double ComInt = (pamt * (Math.pow((1+interest/100), time)) - pamt);
        double finalamount = pamt * (Math.pow((1+interest/100), time));

        System.out.println("The Compound interest = " + ComInt);
        System.out.println("Final Amount = " + finalamount);

    }
}
