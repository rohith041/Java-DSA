package Methods;

import java.util.Scanner;

public class MaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers to find maximum : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        int max = max(a, b, c);
        System.out.println(max + " is the maximum number");

        System.out.println("Enter 3 numbers to find minimum : ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        int min = min(x, y, z);
        System.out.println(min + " is the minimum number");
        sc.close();

    }
    static int max(int a , int b , int c){
        int max = a;
        if(b > max){
            max = b; 
        }
        if(c > max){
            max = c;
        }
        return max;
    }
    static int min(int x, int y, int z){
        int min = x;
        if(y < min){
            min = y;
        }
        if(z < min){
            min = z;
        }
        return min;
    }
}
