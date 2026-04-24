 interface trust
{

   void believe();
    
}

class Faith implements trust{

    public void believe(){
        System.out.println("i have trust and believe you");
    }
}

class honesty implements trust{

    public void believe(){
        System.out.println(" i trust you and your honesty");
    }
}

class love
{
    public void loves(trust fai)
    {
        fai.believe();
    }
}

public class interfaces2 {
    public static void main(String[] args) {
        
        trust fai = new Faith();
        trust hon = new honesty();

        love l = new love();
        l.loves(fai);
        l.loves(hon);
    }
}
