package BasicAndIntermidiate;
import java.util.Scanner;

public class AverageMarks {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.of Subjects : ");
        int sub = sc.nextInt();

        int marks = 0;

        System.out.println("Enter the marks of " + sub + " Subjects ");
        for( int i=1; i<=sub; i++){
            int mark = sc.nextInt();
            marks += mark;
        }
        //int totalmarks = marks;
        double avgmarks = marks / sub ;

        System.out.println("Total marks = " + marks);
        System.out.println("The Average Marks = " + avgmarks);
    }
}
