package MathsForJava;

import java.util.ArrayList;


public class Factors {
    public static void main(String[] args) {
        fact1(20);
        fact2(20);
        fact3(20);
    }

    // O(n)
    static void fact1(int n){
        for (int i = 1; i <= n ; i++) {
            if(n % i == 0){
                System.out.print(i  + " ");
            }
        }
        System.out.println("method1");
    }

    

// optimized O(sqrt(n))                                      but here the values are not sorted
    static void fact2(int n){
        for (int i = 1; i < Math.sqrt(n); i++) {
            
            if(n%i == 0){
              if(n/i == i){
                    System.out.print(i + " ");
                } 
                else{
                    System.out.print(i + " " + n/i + " ");
                }
            }
        }
        System.out.println("method2");
    }


    // as the values are not sorted take an arraylist   here space and time complexity is O(Sqrt(n)

    static void fact3(int n){
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i < Math.sqrt(n); i++) {
            
            if(n%i == 0){
              if(n/i == i){
                    System.out.print(i + " ");
                } 
                else{
                    System.out.print(i + " ");
                    list.add(n/i);               // this will  hold the unsorted factors(20,10,5) only
                }
            }
        }
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }

        System.out.println("method3");
    }
}





