public class Exceptions {
    public static void main(String[] args) {
         

        int i = 0;
        int j = 15;

        int n[] = new int[5];

        try
        {
            j /= i;
            System.out.println("the value of j : " + j);
            System.out.println(n[1]);
            System.out.println(n[15]);
        }
        catch(ArithmeticException e)
        {
            System.out.println(" cant devide by zero ");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("trying to fetch the value out of arraysize");
        }
        
        System.out.println("the value of j : " + j);
    }
}


// this code execute only one exception 
// in order which expection from try block comes first
// it'll execute it 
// rest of the execeptions will be skipped 
// if we want to print all execeptions 
// write saperaate try - catch blocks for every exeception 