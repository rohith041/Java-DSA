class Fun extends Exception{
    public Fun(String s){
        super(s);
    }
}

public class OwnExpection {
    public static void main(String[] args) {
        
        int i = 20; 
        int j = 15;
        
        try{
            j /= i;
            if(j==0)
            throw new Fun("the output will be zero");
        }
        catch (Exception e) {
            System.out.println("something went wrong");
        }
    }
}
