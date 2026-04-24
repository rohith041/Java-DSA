class arun{
    public String write(){
        return "Arun is writing";
    }
    public void watch(){
        System.out.println("Arun is watching");
    }
}
public class methods {
   public static void main(String[] args) {
    arun a = new arun();
    System.err.println(a.write());
    a.watch(); 
    
   } 
}
