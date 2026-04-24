public class operators {
    public static void main(String[] args) {
        //arithmatic Operators

        int num1 = 7;
        int num2 = 7;

        int result1 = ++num1; //first increment the value and fetch it(pre increment)
        int result2 = num2++; //first fetch the value and then increment it (post increment)
        System.out.println(result1);
        System.out.println(result2);
        //Relational Operators
        // returns the boolean value(True or False)

        int x = 6;
        int y = 5;
        boolean r = x<y ;
        boolean o = x>y ;
        boolean h = x<=y;
        boolean i = x>=y;
        boolean t = x==y ;
        boolean hh = x!=y ;
        System.out.println(r);
        System.out.println(o);
        System.out.println(h);
        System.out.println(i);
        System.out.println(t);
        System.out.println(hh);

        double z = 10.6;
        int m = (int)z;
        
        double w = 10.3;
        int n = (int)w;

        boolean d = m==n;
        System.out.println(d);

        // Logical Operators
        // uses logial gates (AND[&&] / OR[||] / NOT[!])
        
        int l = 10;
        int p = 9;
        int q = 8;
        int e = 7;

        boolean g = l>p && q>e;
        boolean j = l>p || q<e;
        boolean u = l<p && q<e;
        boolean df = l<p || q>e;

        System.out.println(g);
        System.out.println(j);
        System.out.println(u);
        System.out.println(df);
        System.out.println(!u);

    }
}

