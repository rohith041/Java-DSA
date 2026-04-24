import java.util.HashMap;
import java.util.Map;

public class Maps {
    public static void main(String[] args) {
        
        Map<String , Integer> student = new HashMap<>();

        student.put("Rohith",99);
        student.put("Shruthi",98);
        student.put("Shiva",89);
        student.put("Vasavi",94);

        // System.out.println(student);
        // System.out.println(student.get("Shruthi"));

        System.out.println(student.keySet());
   
    for(String key : student.keySet()){
        System.out.println(key +" : " + student.get(key));
    } 

    }
}
