// final class stops class inheriting

class creature1{
    public void duck(){
        System.out.println("the duck can swin , fly , walk ");
    }  
} 
/*class creature2 extends creature1 {
    public void swan() {
        System.out.println(" a swan can do what ever duck do");
    }
}*/


// final method  stops method overriding
class Movie{
    public final void show(){
        System.out.println("Rohith's show");
    }
}

/*class Movie1 extends Movie{
    public void show(){
        System.out.println("Arun's show");
    }
}*/

public class FinalKeyword {
    public static void main(String[] args) {
        
        // final variables makes the variable value as constant  

        //final int  n = 04;
        //n= 25;  
        //System.out.println(n);

        creature1 b = new creature1();
        b.duck();
        b.duck();

        
        Movie m = new Movie();
        m.show();


    }
}

