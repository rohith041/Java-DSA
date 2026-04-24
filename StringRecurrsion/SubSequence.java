
import java.util.ArrayList;

public class SubSequence {
    public static void main(String[] args) {
        subSeq("", "abc");
        
        ArrayList<String> list = new ArrayList<>();
        System.out.println(subSeqe("", "abc" , list));

        System.out.println(subSeque("", "abc"));
    }
    static void subSeq(String processed , String unprosessed){
        if(unprosessed.isEmpty()){
            System.out.println(processed);
            return;
        }

        char ch = unprosessed.charAt(0);

        subSeq(processed + ch , unprosessed.substring(1));
        subSeq(processed, unprosessed.substring(1));
    }

 
    

    static  ArrayList<String> subSeqe(String pros , String unpros , ArrayList<String> list){
        if(unpros.isEmpty()){
            list.add(pros);
            return list;
        }

        char  ch = unpros.charAt(0);

        subSeqe(pros + ch, unpros.substring(1), list);
        subSeqe(pros, unpros.substring(1), list);
        return list;
    }


    static ArrayList<String> subSeque(String p , String unp){

        if(unp.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = unp.charAt(0);

        ArrayList<String> left = subSeque(p + ch, unp.substring(1));
        ArrayList<String> right = subSeque(p, unp.substring(1));

        left.addAll(right);
        return left;
    }
}
