package Methods;

import java.util.Scanner;

public class PythagoreanTriplet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Triplet");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        phytha(a, b, c);
        sc.close();

        
    }
    static void phytha(int a , int b , int c){
        if((a*a + b*b) == c*c || (a*a + c*c) == b*b || (b*b + c*c) == a*a){
            System.out.println("The given triplet is a pythagorean Triplet");
        }
        else
         System.out.println("The given triplet is not a pythagorean Triplet");
    }
}
