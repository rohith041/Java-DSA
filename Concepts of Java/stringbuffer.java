public class stringbuffer {
    public static void main(String[] args) {
         
        StringBuffer sb = new StringBuffer("Rohith");

        System.out.println(sb.length());
        System.out.println(sb.capacity());
        
        sb.delete(1, 03);

        System.out.println(sb);
        
        
    }
    
}
