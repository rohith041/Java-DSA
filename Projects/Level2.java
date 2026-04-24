import java.util.Random;
import java.util.Scanner;

public class Level2 {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int generatednumber = random.nextInt(100)+1;
        int attempts = 0;
        int maxattempts = 6;

        System.out.println("DEAR PLAYER WELCOME TO NUMBER GUESSING GAME ");
        System.out.println("Enter the number Between 1 and 100 : ");
        System.out.println("You have only " + maxattempts + " to complate the level");

        int guess;


        
        while(attempts < maxattempts){
            System.out.println("Enter the Number in your Mind  : ");
            guess = sc.nextInt();
            attempts ++ ;

            if(guess < generatednumber ){
                System.out.println("you Entered the Smaller Number ! Try Again ");
            }
            else if(guess > generatednumber ){
                System.out.println("you Entered the Greater Number ! Try Again ");
            }
            else {
                System.out.println("You got the number in  " +  attempts  + " Attempts");
                break;
            }
             System.out.println("Hey you have "  + (maxattempts - attempts) + " left");
        } 
        if(attempts == maxattempts){
            System.out.println("You have reached the limit of your attempts ! The Correct Number is " + generatednumber);
        } 
        sc.close();
    }
}

