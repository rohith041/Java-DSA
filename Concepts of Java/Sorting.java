import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Sorting {
    public static void main(String[] args) {

        Comparator<Integer> com = new Comparator<Integer>() {
            
            public int compare(Integer i , Integer j){
                if(i%10 > j%10)
                   return 1;
                else
                return -1;
            }
        };
        
        ArrayList<Integer> n = new ArrayList<Integer>();

        n.add(45);
        n.add(61);
        n.add(89);
        n.add(94);
        n.add(32);
        n.add(16);
        n.add(13);
        n.add(17);

        Collections.sort(n, com);
        

        for(int nums : n){
            System.out.println(nums);
        }
    }
    
}
