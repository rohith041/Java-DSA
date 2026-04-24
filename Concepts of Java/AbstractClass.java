abstract class Creature{

    public abstract void walk();
    public abstract void swim();           // syntax for method declaration
    public abstract void fly();
    public void eat(){
        System.out.println(" eating");
    }

}

abstract class Human extends Creature{

    public void walk(){
        System.out.println("  walking... ");
    }

    public void swim(){
        System.out.println(" swimming... ");
    }

}

class Duck extends Human{

    public void fly(){

        System.out.println(" Flying... ");
    }

}

public class AbstractClass {
    public static void main(String[] args) {
        
        Duck d = new Duck();

        d.fly();
        d.swim();
        d.walk();
        d.eat();

    }
}
