class A extends Thread{
    public void run(){
        // for(int i =0; i< 10 ; i++)
        // {
        // System.out.println("hi");
        // }
        // try {
        //     Thread.sleep(100);
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }
        // System.out.println("thread A" + " with Priority" + getPriority());
    }
}

class B extends Thread{
    public void run(){
        // for(int i =0; i< 10 ; i++)
        // {
        // System.out.println("Hello");
        // }
        // try {
        //     Thread.sleep(100);
        // } catch (InterruptedException e) { e.printStackTrace();
        // }
        // System.out.println("thread B" + " with Priority" + getPriority());
    }
}
class c extends Thread{
    public void run(){
        // System.out.println("Thread c" + " with Priority" + getPriority());
    }

} 
public class Threads {
    public static void main(String[] args) {
        
        
        A obj = new A();
        B obj1 = new B();
        c obj2 = new c();

        // obj.setPriority(Thread.MIN_PRIORITY);
        // obj1.setPriority(Thread.NORM_PRIORITY);
        // obj2.setPriority(Thread.MAX_PRIORITY);

        
        // int ac = Thread.activeCount();                                 //here the o/p will be 1 because we are calling before thread.start();
        // System.out.println("ACtive threads : " + ac );                     

        obj.start();
        obj1.start();
        obj2.start();

        int ac = Thread.activeCount();                                     // here the o/p will be 4 because we are calling after the Thread.start();
        System.out.println("ACtive threads : " + ac );
        
        System.out.println("Total Stack Traces: " + Thread.getAllStackTraces().size());

    }
}
