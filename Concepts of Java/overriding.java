class Rohith{
    public void show(){
        System.out.println("rohith is in a show");
    }

    public void watch(){
        System.out.println(" rohith is watching the show ");
    }
}
class present extends Rohith{ 
    public void show(){
        System.out.println(" Arun presenting the show ");
        System.out.println(" AND ");
    }
}

public class overriding 
{
 public static void main(String[] args) {
    
    present p = new present();

    p.show();
    p.watch();

 }    
}