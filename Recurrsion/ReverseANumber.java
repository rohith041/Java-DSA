

public class ReverseANumber {
    static int sum = 0;

    
    static boolean reverse(int n){
        if(n == 0){
            return true;
        }
        int rem = n%10;
        sum = sum * 10 + rem;
        reverse(n/10);

        return false;
    }

    // sometimes we need additional variables in athe argument
    // in that case create a new function (helper function)
    static int reverse2(int n){
        int digits = (int) Math.log10(n)  + 1;
        return helper(n , digits);
        }

    private static int helper(int n, int digits) {
      
        if(n %10 == n){
            return n;
        }
        int rem = n %10;
        return rem * (int)Math.pow(10 , digits - 1) + helper(n / 10, digits - 1);
    }

    
    public static void main(String[] args) {
       System.out.println(reverse2(12345));
       System.out.println(reverse(1001));
    }
}
