package Patterns;

public class Pattern34WithStars {
    public static void main(String[] args) {
        pattern7(5);
    }
    static void pattern7(int n){
        for (int row = n; row >=1 ; row--) {
            for (int spaces = n; spaces < n - row; spaces++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}