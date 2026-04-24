class calc{

    public int add( int n1, int n2){
        return n1+n2;

    }

     public int sub( int n1, int n2){
        return n1 - n2;

    }
}
class AdvCalc extends calc{             // upto here single level inheritance

     public int mul( int n1, int n2){
        return n1*n2;

    }

     public int div( int n1, int n2){
        return n1/n2;

    }

}

class Scientificcalc extends AdvCalc{           // multi level inheritance
    
    public double pow(int n1 , int n2){
        return Math.pow(n1, n2);

    }
}



public class Inheritance {
    public static void main(String[] args) {
        
        Scientificcalc sc = new Scientificcalc();

        int r1 = sc.add(55, 55);
        int r2 = sc.sub(55, 55);
        int r3 = sc.mul(55, 55);
        int r4 = sc.div(55, 55);
        double r5 =sc.pow(6, 2);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5);
    }
}
