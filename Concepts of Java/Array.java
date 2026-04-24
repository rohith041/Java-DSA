import java.util.ArrayList;

public class Array {
    public static void main(String[] args) {

        // Syntax
        // datatype variable[] = {values};
        // ex : int n[] = {1,2,3,}; 

        // initalization

        int n[] ={4,5,6,847,63};

        // fetching

        for (int i=0;i<5;i++){
            System.out.println(n[i]);
        }

        // To specify values Dynamically 
        // datatype variable[] = new datatype[size of array]
        // ex: int n[] = new int[4];

        int m[] = new int[6];

        m[0] = 5;
        m[1] = 5;
        m[2] = 32;
        m[3] = 95;
        m[4] = 65;
        m[5] = 61;
        for(int a=0;a<6;a++){
            System.out.println(m[a]);
        }
    }

    public static ArrayList<Integer> asList(int i, int j, int k, int l, int m, int n, int o, int p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'asList'");
    }
}

/*  Draw backs of array
1) fixed sized
2) time comsuming for insertion and upgradation
3) can't access multiple  of data types */
