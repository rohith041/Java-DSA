
@FunctionalInterface
interface A
{
    void show();
    //void run();              //if we remove comments annotation raise the error that 2 methods are not allowd
}


public class FunctionalInterrface {

    public static void main(String[] args) {
        
        A obj = new A() 
        {

            public void show()
            {
                System.out.println("in A show");
            }
            
        };
        obj.show();

    }
}