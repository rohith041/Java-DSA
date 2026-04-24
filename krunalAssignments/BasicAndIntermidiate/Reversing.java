package BasicAndIntermidiate;
public class Reversing {
    public static void main(String[] args) {
        int n = -32561;
        int rev = reverse(n);
        System.out.println(rev);

    }
    static int reverse(int num){
        int result = 0;
        boolean isNegative = num < 0;
        num = Math.abs(num); 
        while(num > 0){

            int rem = num % 10;
            result = result * 10 + rem;

            num /= 10;
        }
        return isNegative ? -result : result ;
    }
}
