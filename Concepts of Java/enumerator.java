enum Status
{
    Running,pending,sucess,failed,rohith;             //we can assign whatever the values we want "these are not in bulit"
}

public class enumerator
{
    public static void main(String[] args) {
        
        Status s =  Status.Running;
        System.out.println(s);

        // to get all the values at a time we use loops

        Status[] ss = Status.values();

        for(Status r : ss)
        {
            System.out.println(r);
        }
    }
}
     

       
