// class A implements Runnable{
//     public void run(){
//         for(int i=0; i<10; i++){
//             System.out.println("hi");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException e) { e.printStackTrace();
//             }
//         }
        
//     }
// }

//using anonymous inner class


// class B implements Runnable{
//     public void run(){
//         for(int i=0; i<10; i++){
//             System.out.println("hello");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException e) { e.printStackTrace();
//             }
//         }
        
//     }
// }

// using lamda expression

public class Runnnable {
    public static void main(String[] args) {
        
        Runnable r1 = new Runnable() 
        {
            public void run(){
                for(int i = 0; i<5; i++)
                {
                    System.out.println("hi");
                    try
                    {
                        Thread.sleep(10);
                    }
                    catch(Exception e)
                    {

                    }
                }
            }
        };
        Runnable r2 = () ->
        {
            for(int i=0; i<5; i++)
            {
                System.out.println("hello");
                try
                {
                      Thread.sleep(10);
                }
                catch(Exception e)
                {

                }
            }
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

    }
}
