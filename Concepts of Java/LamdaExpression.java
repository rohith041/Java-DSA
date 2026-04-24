
@FunctionalInterface
interface Rohith
{
    void watch(String s);
}

public class LamdaExpression {
    public static void main(String[] args) {
        
        // Rohith r = new Rohith()
        // {
        //     public void watch()
        //     {
        //         System.out.println("Rohith watching movie");
        //     }    
        // };
        // r.watch();                    // regular implemention

        Rohith r  = s -> System.out.println("Rohith watching the movie" + s + " ");

        r.watch(" Premalu");
    }
}
