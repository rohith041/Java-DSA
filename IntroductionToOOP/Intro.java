
public class Intro {
    public static void main(String[] args) {
        
        Student s1;    // just declared not created the object yet
        s1 = new Student();  // created the object (or) we can also create as below

        Student s2 = new Student();
        // s2.marks = 68.66;
        System.out.println("s1 Rollno :" + s1.rollno);
        System.out.println("S1 name :" + s1.name);
        System.out.println("S1 Marks :" + s1.marks);
        System.out.println("S2 rollno :" + s2.rollno);
        System.out.println("S2 name :" + s2.name);
        System.out.println("S2 Marks :" + s2.marks);

        s2.marks = 55.5;
        System.out.println("S2 Marks after initalising in main :" + s2.marks);

    }
}

class Student{
    int rollno;
    String name;
    double marks;

    // we need a way to add the values of above 
    // properties object by object

    // we need one word to access every object(this)

    Student(){
        this.rollno = 73;
        this.name = "Rohith";
        this.marks = 79.96;
    }


}