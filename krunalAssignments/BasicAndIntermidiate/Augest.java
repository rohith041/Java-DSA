package BasicAndIntermidiate;
import java.util.Scanner;

public class Augest {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the no.of days  in augest : ");
        int days = sc.nextInt();

        int count = 0 ;

        for(int i=1; i<=days; i++){
            if(i % 2 == 0){
                count +=1;
            }
        }
        System.out.println(count);
    }
}
