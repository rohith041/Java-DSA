package Methods;
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int n = sc.nextInt();

       isNum(n);
       sc.close();

    }
    static int isNum(int n){
        if(n % 2==0){
            System.out.println(n +  " is a even number ");
        }
        else {
            System.out.println(n +  " is a odd number");
        }
        return n;
        
    }
    
}