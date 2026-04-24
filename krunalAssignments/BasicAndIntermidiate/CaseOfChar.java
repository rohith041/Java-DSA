package BasicAndIntermidiate;
import java.util.Scanner;

public class CaseOfChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System. in);

        char ch = sc.next().trim().charAt(0);

        if(ch >= 'a' && ch <='z'){
            System.out.println(ch + " is a Lower Case Letter");
        }
        else
        System.out.println(ch + " is a Upper Case Letter");


       
    }
}
