class Student{
    String name;
    int marks;

    public Student()
    {

        System.out.println("  The object created and the constructor executed ");
    }
}

public class anonymousobject {
    public static void main(String[] args) {
        new Student();
    }
}
