

public class Fibonacci {
    public static void main(String[] args) {
        int ans = fibo(10);
        System.out.println(ans);

        long ans2 = fibowithformula(10);
        System.out.println(ans2);
        
        for (int i = 0; i < 11; i++) {
            System.out.println(fibowithformula2(i));
        }
    }

    static int fibo(int n){
        if(n < 2){
            return n;
        }
        return fibo(n - 1) + fibo(n-2);
    } 
    static long fibowithformula(int n){
        return (long) ((Math.pow((1 + Math.sqrt(5))/2 , n) - Math.pow((1 - Math.sqrt(5))/2 , n)) / Math.sqrt(5)) ;
    }

    static long fibowithformula2(int n){
         return (long) ((Math.pow((1 + Math.sqrt(5))/2 , n)));
    }
}
