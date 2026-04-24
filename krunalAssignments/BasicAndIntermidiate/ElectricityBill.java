package BasicAndIntermidiate;
// 0-50 Units: Rs. 1.95 per unit. 
// 51-100 Units: Rs. 3.1 per unit. 
// 101-200 Units: Rs. 3.4 for the first 100 units, and Rs. 4.8 for the next 100 units. 
// Above 200 Units: Rates increase with consumption, reaching up to Rs. 10 per unit for consumption exceeding 800 units. 


import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Privious month Units : ");
        int pu = sc.nextInt();

        System.out.print("Enter Current month Units : ");
        int cu = sc.nextInt();

        int units = cu - pu;
        double bill;

        if(units <= 50){
            bill = units*1.95;
        }
        else if(units > 50  &&  units <= 100){
            bill = units * 3.1;
        }
        else if(units > 100 && units <= 200){
            bill = ((units - 100) * 4.8) + (100 * 3.1);
        }
        else{
            bill = units * 10 ;
        }
        System.out.println("Bill  for units "+ units + " = " + bill);
        
        
    }
}
