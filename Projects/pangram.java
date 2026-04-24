import java.util.Scanner;

public class pangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    }static boolean isPangram(String sentence){
        boolean[] alphabet = new boolean[26];

        for(int i=0; i<sentence.length();i++){
            char ch = sentence.charAt(i);
            if(ch >= 'a' && ch <='z'){
                alphabet[ch - 'a'] = true;
            }
        }
        for(boolean present : alphabet){
            if(!present) 
            return false;
        
        }
        return true;
    }

}
