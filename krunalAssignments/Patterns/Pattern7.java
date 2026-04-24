package Patterns;

public class Pattern7 {
    public static void main(String[] args) {
        
    }
    static void pattern7(int n){
        for (int row = n; row >=1 ; row--) {
            for (int spaces = 1; spaces <= n - row; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
