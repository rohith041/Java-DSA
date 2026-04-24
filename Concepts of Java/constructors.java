class Student{
    int age;
    String name;
    Double marks;
    char grade;

    /* creating a constructor
    constructor is a special method which has a name same as its class name and doesnot retuen any value*/
    
    public Student(){     // default constructor

        age = 21;
        name = "Rohith";
    }

    /*  we can also pass the values using  parameterized constructors
         * this works by passing the parameters while creating the constructor
         * 
         * refer next constructor
    */ 

    public Student(int a , String n){

        age = a;
        name = n ;
    }

    public Student(Double marks , char grade){

        this.marks = marks;
        this.grade = grade;
    }
         
}

public class constructors {
    public static void main(String[] args) {
        
        Student s = new Student();
        Student s1 = new Student(18 , "manoj");
        Student s2 = new Student(93.5 , 'A');

        System.out.println(s.age + " : " + s.name );
        System.out.println(s1.age + " : " + s1.name );
        System.out.println(s2.marks + " : " + s2.grade);
        
    }
}
