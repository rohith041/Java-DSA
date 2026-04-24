package BasicAndIntermidiate;
import java.util.Scanner;

public class Faactors {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to find the factors : ");
        int n = sc.nextInt();

        for(int i=1; i<=n ;i++){
            if( n%i==0){
                System.out.println(i);
            }
        }

    }
}
