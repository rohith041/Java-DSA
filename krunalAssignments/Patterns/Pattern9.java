package Patterns;

public class Pattern9 {

    public static void main(String[] args) {
        pattern9(5);
    }
    static void pattern9(int n){
        for (int row = 0; row < n; row++) {
            for (int spaces = 1; spaces <=  row; spaces++) {
                System.out.print(" ");
            }
            for(int col = 1; col <= 2*(n - row)-1; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}