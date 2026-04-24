public class SkipChar {

    public static void main(String[] args) {
        skip("", "aeiou");
        System.out.println(Skip("aeiou"));
    }
    
    static void skip(String Processed , String UnProcessed){

        if(UnProcessed.isEmpty()){
            System.out.println(Processed);
            return;
        }

        char ch = UnProcessed.charAt(0);

        if(ch == 'a' ){
            skip(Processed, UnProcessed.substring(1));
        }
        else{
            skip(Processed + ch, UnProcessed.substring(1));
        }
    }

    static String Skip(String UnProcessed){
        
        if(UnProcessed.isEmpty()){
            return "";
        }

        char  ch = UnProcessed.charAt(0);
        if(ch == 'a' ){
            return Skip(UnProcessed.substring(1));
        }
        else{
            return ch + Skip(UnProcessed.substring(1));
        }
    }
}