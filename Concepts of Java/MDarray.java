public class MDarray {
    public static void main(String[] args) {
        // using random generator using "math" library 
        
        int nums[][]= new int [3][3];                // initalizing the multi dimentional array 
       

        for(int i=0; i<3; i++){

            for(int j=0; j<3; j++){                  // two loops for initalizing the values into the array

                 nums[i][j] = (int)(Math.random() * 10);      // random generator will generate the double values should be type casted into int
                 
            }
        }  
           


        for(int i=0; i<3; i++){

            for(int j=0; j<3; j++){                             // loops for fetching the generated values

                System.out.print(nums[i][j] + " ");

            }
            System.out.println();

        }
    }
}
