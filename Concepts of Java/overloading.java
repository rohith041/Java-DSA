class calculator{
    public int add(int n1, int n2){
        return n1+n2;
    }
    public int add(int n1,int n2, int n3){
        return n1+n2+n3;
    }
    public double add(double n1, int n2){
        return n1+n2;
    }
}
public class overloading {
    public static void main(String[] args) {
        calculator calc = new calculator();
        double r = calc.add(5.5, 05);
        System.out.println(r);
    }
}
