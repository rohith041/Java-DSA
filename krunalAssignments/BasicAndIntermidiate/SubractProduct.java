package BasicAndIntermidiate;
public class SubractProduct {
    public static void main(String[] args) {
        
        int num = 12345;
        int pro = 1;
        int sum = 0;

        while (num > 0) {
           int rem =num % 10;
           pro *=rem;
           sum +=rem;
           num /=10;
        }
        int result = pro - sum;

        System.out.println("product of digits : " + pro);
        System.out.println("sum of digits : " + sum);
        System.out.println("Product - sum : " + result);
        
    }
}
