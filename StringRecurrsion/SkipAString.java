public class SkipAString {
    public static void main(String[] args) {
        String s = "rohithappleshruthi";
        System.out.println(skipapple(s));

        String s1 = "rohithappeshruthi";
        System.out.println(SkipAppNotApple(s));
        System.out.println(SkipAppNotApple(s1));
    }

    static String skipapple(String UnProcessed){

        if(UnProcessed.isEmpty()){
            return  "";
        }

        if(UnProcessed.startsWith("apple")){
            return skipapple(UnProcessed.substring(5));
        }
        else{
            return UnProcessed.charAt(0) + skipapple(UnProcessed.substring(1));
        }
    }

    static String SkipAppNotApple(String UnProcessed){

        if(UnProcessed.isEmpty()){
            return  "";
        }

        if(UnProcessed.startsWith("app") && !UnProcessed.startsWith("apple") ){
            return SkipAppNotApple(UnProcessed.substring(3));
        }
        else{
            return UnProcessed.charAt(0) + SkipAppNotApple(UnProcessed.substring(1));
        }
    }
}
