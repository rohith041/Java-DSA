public class loops {
    public static void main(String[] args) {  
        //while loop  
         //(runs until the condition becomes false)
        
        int i = 1;   // initial value 
        while (i<=3) 
        {
            System.out.println("This is Rohith" + i); 
            i++;
        }
        // do  while loop 
        //(first runs the statement once and then check for the condition)

        int j = 1;
        do
        {
            System.out.println("programming with java");
            j++;
        }while(j<=2);

        //for loops 

        for(int k= 0; k< 2; k++)
        {
            System.out.println("hello");
        }

        // calander for working hours and days
        for (int d=1; d<=5; d++)
        {
            System.out.println("Day" + d);
            
            for(int h=1; h<=8;h++)
            {
                System.out.println("  "+(h+8) + "-"+ (h+9));
                // here (h+8) are the starting hours 
                // these should be written in brackets to avoid concatenation with the string which gives abnormal values 
            }
        }
    }
}
