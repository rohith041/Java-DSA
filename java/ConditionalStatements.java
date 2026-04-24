public class ConditionalStatements{
    public static void main(String[] args){
        // if else statement

        int n = 50;
        if(n%2==0){
            System.out.println("The number " + n + " is even");
        }
        else{
            System.out.println("The number " + n + " is odd");
        }
         int m = 99;
        if(m%2==0){
            System.out.println("The number " + m + " is even");
        }
        else{
            System.out.println("The number " + m + " is odd");
        }

        // simple if statement
 
        boolean  sd = true;
        System.out.println(sd); // not required 
        if(sd=true){
            System.out.println("this is rohith");
        }

        //if - else if - else ladder

        int marks = 90;
        
        if(marks>=90){
            System.out.println("Grade = A");
        }
        else if (marks >= 80 && marks <90 ){
            System.out.println("Grade = B");
        }
        else if (marks >=65 && marks <80 ){
            System.out.println("Grade = C");
        }
        else{
            System.out.println("Fail");
        }

        // Ternary operator 

        int a = 13;
        int result = 0;

        result = a%2==0  ? 10 : 20;  
        // if the value is true it will print 1st value which is after '?' if false prints 2nd value which is after ':' 

        System.out.println(result);
    }
}