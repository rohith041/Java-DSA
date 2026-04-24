
import java.util.ArrayList;

public class AmazonDice {
    public static void main(String[] args) {
        dice("", 4);
        System.out.println(dice1("", 6));

        diceFAce("", 9, 12);
        System.out.println(diceFace1("", 4, 6));
    }

    static  void dice(String p , int target){

        if(target == 0){
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= 6 && i <= target; i++) {
            dice(p + i, target - i);
        }
    }


    static  ArrayList<String> dice1(String p , int target){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list =new ArrayList<>();
        for (int i = 1; i <= 6 && i <= target ; i++) {
            list.addAll(dice1(p + i, target - i));
        }
        return list;
    }



    static  void diceFAce(String p , int target , int face){             // if we are given the no.of faces not equal to 6 then

        if(target == 0){
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= face && i <= target; i++) {
            diceFAce(p + i, target - i , face);
        }
    }

    static  ArrayList<String> diceFace1(String p , int target , int face){
        if(target == 0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list =new ArrayList<>();
        for (int i = 1; i <= 6 && i <= target ; i++) {
            list.addAll(diceFace1(p + i, target - i , face));
        }
        return list;
    }
}