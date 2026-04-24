class Student{
    String name;
    int rlno;
    static String branch;

    public void show(){
    System.out.println(name + " : " + rlno  +" : " + branch);
}

}


public class Staticvariable
{
    public static void main(String[] args)
    {
        Student s1 = new Student();
        s1.name = "Rohith";
        s1.rlno = 273;
       // s1.branch = "";           now also the output will be same 

        Student s2 = new Student();
        s2.name =  "manoj";
        s2.rlno = 289; 
        //s2.branch = "";

        Student s3 = new Student();
        s3.name =  "arun";
        s3.rlno = 286;
        Student.branch = "Information Technology";

        s1.show();
        s2.show();
        s3.show();
    }
}
