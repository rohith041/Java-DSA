package BasicAndIntermidiate;
import java.util.Scanner;


public class NcrNpr {

    public static long factorial(int num) {
        long fact = 1;
        for(int i=1; i<=num; i++){
        fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

        System.out.print("Enter the value of r : ");
        int r = sc.nextInt();

        if(r > n || n < 0 || r <0){
            System.out.println("Invalid Input ");
            return;            
        }
        long ncr = factorial(n) / (factorial(r) * factorial(n - r));
        long npr = factorial(n) /  factorial(n-r);

        System.out.println("Ncr = " + ncr);
        System.out.println("Npr = " + npr);
    }
}
