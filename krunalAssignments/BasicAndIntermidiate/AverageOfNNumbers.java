package BasicAndIntermidiate;
import java.util.Scanner;

public class AverageOfNNumbers {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        

        System.out.print("Enter the no.of numbers you what to input : ");
        int n = sc.nextInt();

        int sum =0;

        System.out.println("Enter "+ n + "numbers");

        for(int i=0; i<n; i++){
            int num = sc.nextInt();
            sum +=num;
        }
        double avg = (sum/n);
        System.out.println("The average is" + avg);

    }
}
