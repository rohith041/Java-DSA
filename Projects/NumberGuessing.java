import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int generatednumber = random.nextInt(100)+1;
        int attempts = 0;

        System.out.println("DEAR PLAYER WELCOME TO NUMBER GUESSING GAME ");
        System.out.println("Enter the number Between 1 and 100 : ");

        int guess;


        while(true){
            System.out.println("Enter the Number in your Mind  : ");
            guess = sc.nextInt();
            attempts ++ ;

            if(guess < generatednumber ){
                System.out.println(" You Entered the Smaller Number ! Try Again ");
            }
            else if(guess > generatednumber ){
                System.out.println("You Entered the Greater Number ! Try Again ");
            }
            else {
                System.out.println("You got the number in  " +  attempts  + " Attempts");
                break;
            }
        }
        sc.close();
    }
}
