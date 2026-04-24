class student {
    String name;
    int rlno;
     static String dept;

    static{
        dept = "Information Technology";
    }

    public void show(){

        System.out.println(name + " : " + rlno + " : " + dept);
    }
}

public class staticblock {
    public static void main(String[] args) {
        
        student s = new student();
        s.name = "rohith";
        s.rlno = 273; 

        student s1 = new student();
        s1.name = "jhansi";
        s1.rlno = 276;

        student s2 = new student();
        s2.name = "shruthi";
        s2.rlno = 233;

        s.show();
        s1.show();
        s2.show();

    } 
}
