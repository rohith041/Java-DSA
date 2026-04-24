package Methods;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {

        Scanner sc =  new Scanner(System.in);

        System.out.println("Enter the marks : ");
        int marks = sc.nextInt();

        catogory(marks);
        sc.close();

    }
    static void catogory(int marks){
        if(marks > 90  &&  marks <= 100){
            System.out.println("Grade = AA "  );
        }
        else if (marks > 80  &&  marks <=90) {
           System.out.println("Grade =  AB "  );
        }
        else if (marks > 70  &&  marks <=80) {
            System.out.println("Grade = BB "  );
        }
        else if (marks > 60  &&  marks <=70) {
            System.out.println("Grade = BC "  );  
            }
        else if (marks > 50  &&  marks <=60) {
            System.out.println("Grade = CD "  );        
        }
        else if (marks > 40  &&  marks <=50) {
            System.out.println("Grade = DD "  );        
        }
        else if(marks > 0  &&  marks <=40) {
            System.out.println("Grade = FAIL "  );        
        }
        else
            System.out.println("invalid marks entered");
    }
}
