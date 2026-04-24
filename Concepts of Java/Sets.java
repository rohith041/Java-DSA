import java.util.*;

public class Sets {
    public static void main(String[] args) {
        Set<Integer> n = new TreeSet<Integer>();

        n.add(5914);
        n.add(54);
        n.add(559);
        n.add(46);
        n.add(56);
        n.add(56);
        n.add(5914);
        n.add(54);
        n.add(559);
     
        for(int num : n){

        System.out.println(num);
        }
    }
}
