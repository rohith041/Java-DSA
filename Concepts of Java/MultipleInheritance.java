interface A
{
    void eat();
}
interface B extends A
{
    void run();
}

interface C 
{
    void drink();
}

class D implements B,C
{
    public void eat()
    {
        System.out.println("eating");
    }
    public void run()
    {
        System.out.println("running");
    }

    public void sleep()
    {
        System.out.println("sleeping");
    }
    public void drink()
    {
        System.out.println("drinking");
    }
}
public class MultipleInheritance
{
    public static void main(String[] args) {
        D obj = new D();

        obj.eat();
        obj.sleep();
        obj.run();
        obj.drink();
    }
}    
