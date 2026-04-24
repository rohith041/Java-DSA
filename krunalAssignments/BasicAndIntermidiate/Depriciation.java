package BasicAndIntermidiate;
import java.util.Scanner;

public class Depriciation {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial value : ");
        double inival = sc.nextDouble();

        System.out.print("Enter depreciation rate : ");
        double deprate = sc.nextDouble();

        System.out.print("Enter no.of years : ");
        double years = sc.nextDouble();

        sc.nextLine();

        System.out.println("Enter Simple_depriciation or compound_depriciation");
        String dep = sc.nextLine();

        if(dep.equals("Simple_depriciation")){

            double Simple_Depre = (deprate * inival * years) / 100;
            double final_value = inival - Simple_Depre;

            System.out.println("Final depreciation value  = " + final_value);
        }
        else{
            double Compoud_depre_final_value = inival * Math.pow((1 - deprate/100), years);
            System.out.println("final Compound Depriciation value = " + Compoud_depre_final_value);
        
        }

        

        

    }
}
