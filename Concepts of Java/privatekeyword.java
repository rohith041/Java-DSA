class Employee{

    private int age;
    private String name;

    public void setage( int a){
        age = a;
    }

    public void setname(String n){
        name = n;

    }

    public int getage(){
        return age;

    }
    public String getname(){
        return name;
    }
}


public class privatekeyword {
    public static void main(String[] args) {
        
        Employee  e = new Employee();

        e.setage(21);
        e.setname("Rohith");

        e.getage();
        e.getname();

        Employee  e1 = new Employee();

        e1.setage(23);
        e1.setname("Rahul");

        e1.getage();
        e1.getname();

        System.out.println("age = "  + e.getage()  +  " and " + "name = " + e.getname() );
        System.out.println( "age = " +  e1.getage() +  " and " + "name = " + e1.getname() );
    }
}
