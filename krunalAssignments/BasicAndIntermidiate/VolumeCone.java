package BasicAndIntermidiate;
import java.util.Scanner;

public class VolumeCone {
    public static void main(String[] args) {
        
        Scanner sc =  new Scanner(System.in);

        double pi =3.14;

        System.out.println("Enter the height of cone : ");
        int h = sc.nextInt();
        System.out.println("Enter the radius of cone : ");
        int r = sc.nextInt();

        double vol = (pi *(r*r) *h)/3;

        System.out.println("Volume = " + vol);
    }
}
