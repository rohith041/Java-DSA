public class Wrapper
{
    public static void main(String[] args)
    {

        int n1 = 7;

        //Integer n2 =  new Integer(n1);         //boxing manually
        Integer n2 =n1;                     // auto-boxing
        //int n3 = n2.intValue();            // unboxing manually
        int n3 = n2;                        // auto-unboxing
        System.out.println(n3);

        boolean b1 = true;
        Boolean b2 = b1;
        boolean b3 = b2;

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);


        float f1 = 5.6f;
        Float f2 = f1;
        float f3 = f2;

        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);

        double d1 = 3.6;
        Double d2 = d1;
        double d3 = d2;


        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);

        short s1 = 2;
        Short s2 = s1;
        short s3 = s2;

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        byte by1 = 9;
        Byte by2 = by1;
        byte by3 = by2;

        System.out.println(by1);
        System.out.println(by2);
        System.out.println(by3);

        char c1 = 'R';
        Character c2 = c1;
        char c3 = c2;

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        
        long l1 = 3561121;
        Long l2 = l1;
        long l3 = l2;

        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);


    }
}
