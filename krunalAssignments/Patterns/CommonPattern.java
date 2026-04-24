package Patterns;

public class CommonPattern {
    public static void main(String[] args) {
        // pattern1(5);
        // newline();
        // pattern2(5);
        // newline1();
        // pattern3(5);
        // newline2();
        // pattern4(5);
        // newline3();
        // pattern5(5);
        // newline4();
        //pattern28(5);
        //pattern30(5);
        // pattern17(5);
        pattern31(4);
    }

    

    
     static void pattern17(int n){
        for(int row=1; row <= 2*n; row++){
            int TotalCols = row > n ? 2 * n - row : row;
            for(int spaces = 0; spaces < n-TotalCols; spaces++){
                System.out.print("  ");
            }
            for(int col = TotalCols; col >=1; col--){
                System.out.print(col + " ");
            }
            for(int col = 2; col <=TotalCols; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }

    // with spaces
        static void pattern28(int n) {
        for(int row = 0; row <2 *n; row++){
            int TotalColsInRow = row > n ? 2 * n - row : row;

            int noOfSpaces = n - TotalColsInRow;
            for(int s=0; s< noOfSpaces; s++){
                System.out.print(" ");
            }
            for(int col=0; col< TotalColsInRow; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern30(int n){
        for(int row=1; row <= n; row++){
            for(int s = 0; s< n-row; s++){
                System.out.print("  ");
            }
            for(int col =row; col >=1; col--){
                System.out.print(col + " ");
            }
            for(int col =2; col <=row; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }  
    }
    static void pattern31(int n){
        n = 2*n;
        for (int row = 0; row <= n; row++) {
            for (int col = 0; col <= n; col++) {
                int elements = Math.min(Math.min(row, col), Math.min(n-row, n-col));
                System.out.print(elements + " ");
            }
            System.out.println();
            
        }
    }
   
}
