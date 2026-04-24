package BasicAndIntermidiate;
import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter three numbers ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // if(a > b  && a > c)
        // {
        //     System.out.println(" 'a' is the bigger number" + a );
        // }
        // else if( b > c)
        // {
        //     System.out.println(" 'b' is the bigger number " + b );
        // }
        // else
        // {
        //     System.out.println(" 'c' is the bigger number" + c);
        // }

        //(or)

        // int max =a;

        // if(b > max){
        //     max= b;
        // }
        // if(c > max){
        // max = c;
        // }
        // System.out.println(max);


        //(or)

        int max =Math.max(a,Math.max(b, c));

        System.out.println(max);
    }
}
