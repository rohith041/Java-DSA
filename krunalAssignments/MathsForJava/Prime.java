package MathsForJava;

public class Prime {
    public static void main(String[] args) {
        int n = 39;
        // for(int i= 1; i<= n; i++){
        //     System.out.println(i + " " + isPrime(i));
        // }
        System.out.println(n + " " + isPrime(n));
       
    }

     static boolean isPrime(int n) {
        
        if(n <= 1){
            return false;
        }

        int s = 2;
        while (s * s <= n) {
            if(n % s == 0){
                return false;
            }
            s++;
        }
        return true;
    }

}
