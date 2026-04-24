// write a java prog that prints hello world 5 times without using loops / multiple print statements in one function and each function should execute only one time



public class SimpleEx {
    public static void main(String[] args) {
        messsage();
    }
    static void messsage(){
        System.out.println("Hello World");
        messsage1();
    }

    static void messsage1(){
        System.out.println("Hello World");
        messsage2();
    }

    static void messsage2(){
        System.out.println("Hello World");
        messsage3();
    }

    static void messsage3(){
        System.out.println("Hello World");
        messsage4();
    }

    static void messsage4(){
        System.out.println("Hello World");
    }
}
