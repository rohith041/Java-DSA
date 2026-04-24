class Outer
{

    
    
    public int add(int a, int b)
    {
        a = 2;
        b = 6;
        return a+b;
    }
    class Inner
    {
        

        public int mul(int c, int d)
        {
             c = 4;
             d = 5;
            return c*d;
        }
    }


}

public class innerclass {
    public static void main(String[] args) {
        
        Outer o = new Outer();
        int r1 = o.add(0, 0);
    
        Outer.Inner i = o.new Inner();
        int r2 = i.mul(0, 0);

        System.out.println(r1);
        System.out.println(r2);
        
    }
}
