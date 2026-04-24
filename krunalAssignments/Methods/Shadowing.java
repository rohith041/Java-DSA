package Methods;

public class Shadowing {
    static int x = 10;         // this will be hidden (shadowed) on line 9

    public static void main(String[] args) {
        System.out.println(x);

        int x ; // the main block  variable is not shadowd when an same variable is creadted(defined) in inner block
        x= 50;   // the main block variable is shadowed when it is instantiated
        System.out.println(x);
        
    }
    static void show(){
        System.out.println(x);
    }
}
