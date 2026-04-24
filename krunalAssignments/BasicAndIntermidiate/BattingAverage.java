package BasicAndIntermidiate;
import java.util.Scanner;

public class BattingAverage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.of runs scored by batter : ");
        int runs = sc.nextInt();

        System.out.print("Enter the no.of times batsman out : ");
        int outs = sc.nextInt();

        double batavg = runs / outs;

        System.out.println("The Batting average is : " + batavg);
    }
}
