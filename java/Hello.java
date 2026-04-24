class Main{

    public String show(String s){
        return s;
    }
}

public class Hello {
    public static void main(String[] args) {
        Main m = new Main();
        System.out.println(m.show("hello world"));        
    }
}
