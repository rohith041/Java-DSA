public class Typeconversion {
    public static void main(String[] args) {
        float f = 5.6f;
        int x = (int)f;

        int a = 275;
        byte k = (byte)a;


        System.out.println(x);
        System.out.println(k);

        //type promotions
        byte m =10;
        byte n =30;
        int r = m*n;       // here  r value is out of byte range nad it is promoted to int
        System.out.println(r);
    }
    
}
 