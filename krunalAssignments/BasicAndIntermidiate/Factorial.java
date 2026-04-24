package BasicAndIntermidiate;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number to find factorial : ");
        int n = sc.nextInt();
        int result = 1;

        if(n ==0 && n == 1 ){
            System.out.println("Factorial of " + n + " is " +  result);
        }
        if(n <0){
            System.out.println("factorial is undifined for negative nums");
        }
        else {

            for(int i=n; i>=2; i--){
            result = result *i;
            
        }
        System.out.println("Factorial of " + n + " is " + result);
    } 
       
    }
        

    }

