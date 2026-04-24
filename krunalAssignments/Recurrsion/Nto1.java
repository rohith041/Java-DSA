package Recurrsion;

public class Nto1 {
    
    public static void main(String[] args) {
        both(5);
        numsbefore(5);
        nums(5);
        concept(5);
       
    }
    static void numsbefore(int n){
        if(n == 0){
            return;
        }
        System.out.print(n + " ");
        numsbefore(n-1);
    }
    static void nums(int n){
        if (n == 0) {
            return;
        }
        nums(n-1);
        System.out.print(n + " ");
    }
    static void both(int n){
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        both(n - 1);
        System.out.print(n + " ");
    }

    // concept to be understood --n and n--

    static void concept(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        concept(--n);
        // concept(n--)  this prints n for infinitely 
       
    }
}
