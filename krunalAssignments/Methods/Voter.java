package Methods;

import java.util.Scanner;

public class Voter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the age of the person : ");
        int age = sc.nextInt();

        isEligible(age);
        sc.close();


    }
    static int isEligible(int age){
        if(age >= 18) System.out.println("The person is eligible to vote ");
        else System.out.println("The person is not eligible to vote ");

        return age;
    }
}
