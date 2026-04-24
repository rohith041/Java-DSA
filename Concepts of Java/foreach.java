 /* 
for each (or) enhanced for loop
 syntax : 
 for( datatype variable : from where to fetch the value);
 */

public class foreach {
    public static void main(String[] args) {
        
        int arr[] = {1,2,3};

        for(int n : arr){
            System.out.println(n);
        }
    }
}
