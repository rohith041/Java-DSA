interface bird
{

    void eat();
    void fly();
    
}

class Duck implements bird
{

    public void eat()
    {
        System.out.println("the duck is eatimg");
    }

     public void fly()
    {
        System.out.println("the duck is flying");
    }

}


public class interfaces
{
    public static void main(String[] args) {
        
        Duck d = new Duck();

        d.eat();
        d.fly();
    }
    
}


/*
interface trust
{
    void believe();
}
class Faith implements trust
{
    public void believe ()
    {
        System.out.println("i believe in you");
    }
}
class honesty implements trust
{
    public void believe()
    {
        System.out.println("i'm honest to you");
    }
} 

class love
{
    public void loves(trust fai)
    {
        fai.believe();
    }
}

public class interfaces
{
    public static void main(String[] args) {
        
        trust fai = new Faith();
        trust hon = new honesty();

        love l = new love();
        l.loves(fai);


    }
}
    */