package Methods;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int num = sc.nextInt();

        if(isPalin(num) == true){
          System.out.println("The number " + num + " is palindrome");
        }
        else{
            System.out.println("The number " + num + " is not palindrome");
        }
        sc.close();

        
    }
    static boolean isPalin(int num){
        int orgnum = num;
        int sum = 0;
        while(num > 0){
            int rem = num % 10;
            sum = ((sum*10) + rem);
            num /= 10;
        }
        return sum == orgnum;
    }
}
