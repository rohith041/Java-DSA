package MathsForJava;

public class SquareRoot {
    public static void main(String[] args) {
        int n = 40;
        int p = 3;

        System.out.println(sqrt(n, p));
        System.out.printf("%.3f" , sqrt(n, p));
        
    }
    static double sqrt(int n, int p){               // p is the decimal values
        int s = 0;
        int e = n;

        double root = 0.0;

        while (s < e){
            int mid = s + (e - s) / 2;

            if(mid * mid == n ){
                return mid;
            }
            if(mid * mid < n){
                e = mid - 1;
            }
            else{
                s = mid + 1;
            }
        }
        double incr = 0.1;

        // loop  for how many decimal points
        for (int i = 0; i < p; i++) {
            while(root * root <= n){
                root += incr;
            }
            root -= incr;                                   // in case if root * root is greater than the target
            incr /= 10;                                     // 1st 0.1 next 0.01 next 0.001 .........
        }
        return root;
    }
}
