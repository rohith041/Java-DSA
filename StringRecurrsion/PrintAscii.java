
import java.util.ArrayList;

public class PrintAscii {
    public static void main(String[] args) {
    
        //normally 
        char ch = 'a';
        System.out.println(ch + 0);


        ascii("", "abc");


        System.out.println(asciii("", "abc"));
    }

    static void ascii(String p , String unp){

        if(unp.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = unp.charAt(0);

        ascii(p + ch, unp.substring(1));
        ascii(p, unp.substring(1));
        ascii(p + (ch + 0 ), unp.substring(1));
    }

    static ArrayList<String> asciii(String p , String unp){
        if(unp.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = unp.charAt(0);

        ArrayList<String> first = asciii(p + ch , unp.substring(1));
        ArrayList<String> second = asciii(p, unp.substring(1));
        ArrayList<String> third = asciii(p + (ch + 0), unp.substring(1));

        first.addAll(third);
        first.addAll(second);
        return first;
    }

}
