package ArrayAndArrayList;

public class Syntax {
    public static void main(String[] args) {
        
        // declaration syntax
        // datatype[] var_name = new datatype[size];

        // Example :- store 5 roll nums
        int[] rlno = new int[5];
        System.out.println(rlno[2]);

        // or direct initalization
        int[] rlno1 = {1,2,3,4,6}; 
        System.out.println(rlno1[2]);

        char[] grade = new char[5];; 
        System.out.println(grade[2]);

        String[] st = new String[5];; 
        System.out.println(st[2]);

        byte[] by = new byte[5];; 
        System.out.println(by[2]);

        float[] flo = new float[5];; 
        System.out.println(flo[2]);

        double[] point = new double[5];; 
        System.out.println(point[2]);

        short[] num = new short[5];; 
        System.out.println(num[2]);

    }
}
