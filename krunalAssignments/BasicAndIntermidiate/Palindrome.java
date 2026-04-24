package BasicAndIntermidiate;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int n = sc.nextInt();

        int org = n;
        int num = 0;

        while (n>0) {

            int rem = n%10;
            num = num * 10 + rem;
            n /= 10;
        }
        if(org == num){
            System.out.println(org +  " is a palindrome number");
        }
        else{
        System.out.println(org + " is not a palindrome number");
        }
    }
}
