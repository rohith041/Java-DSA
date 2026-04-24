package BasicAndIntermidiate;
import java.util.Scanner;

public class Infinitesum {
    public static void main(String[] args) {
        
        Scanner sc =new Scanner(System.in);
        int sum = 0;

        System.out.println("enter the numbers to perform operation:");

        while (true) {
            String input = sc.next();
            if (input.equals("x")) {
                break;
            }
            try{
                int num = Integer.parseInt(input);
                sum += num;
            }
            catch(NumberFormatException e){
                System.out.println("Invalid Input! Please enter a number or 'x' to stop.");
            }
        }
        System.out.println("Sum of the numbers :" + sum);
    }
}
