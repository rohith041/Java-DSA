

import packages.A;
import packages.B;

public class Main {
    public static void main(String[] args) {
        
        A  a= new A();
        B b = new B();

        int r1 = a.add(55, 65);
        int r2 = b.sub(5,2);

        System.out.println(r1);
        System.out.println(r2);
    }
    
}
