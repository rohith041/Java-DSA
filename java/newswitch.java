public class newswitch {
    public static void main(String[] args) {
        
        //alarm as per the day of a week

        String day = "monday";
        String result = "";

        // using a variable say "result"   (or) we can remove the variable amnd directly write as an expression 
        /*switch(day) {   

            case "saturday","sunday" -> result = "9am";
            case "monday" -> result = "7am";
            default -> result = "8am";
        }
        System.out.println(result);*/

        //using yeild (remove arrow and use colon and yield keyword)

        result = switch(day){
            case "saturday","sunday" : yield "9am";
            case "monday"  :yield "7am";
            default  :yield "8am";
        };
        System.out.println(result);
    }    
}
