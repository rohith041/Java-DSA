package BasicAndIntermidiate;
import java.util.Scanner;

public class Armstrong
{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number : ");
        int num = sc.nextInt();

        int orgnum = num;
        int result = 0;
        int  n = String.valueOf(num).length();


        while(num > 0){
            int digit = num % 10 ;
            result += Math.pow(digit, n);
            num /=10;
        }
        if(result == orgnum) {
            System.out.println(orgnum + " is a armstrong number");
        }
        else
         System.out.println( orgnum + " is not a armstrong number");

        Math.addExact(5, 8);
    }
    
}
