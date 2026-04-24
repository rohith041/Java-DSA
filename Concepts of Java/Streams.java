import java.util.ArrayList;
import java.util.List;
//import java.util.stream.Stream;

public class Streams {
    
    public static void main(String[] args) {
        
        List<Integer> nums = new ArrayList<>();
        
        nums.add(15);
        nums.add(6);
        nums.add(56);
        nums.add(14);
        nums.add(1);
        nums.add(7);
        nums.add(8);
        System.out.println(nums.size());
        

        // int sum =0;
        // for(int n : nums){
        //     if(n%2==0){
        //         n= n*2;
        //         sum= sum +n;
        //     }  
        // }
        // System.out.println(sum);

    //     Stream<Integer> s1 = nums.stream();
    //     Stream<Integer> s2 = s1.filter(n -> n%2==0);
    //     Stream<Integer> s3 = s2.map(n -> n*2);
    //     int result = s3.reduce(0,(c,e) -> (c+e) );
        
    //     System.out.println(result);
//(or)
        // int result = nums.stream()
        //                 .filter(n-> n%2==0)
        //                 .map(n -> n*2)
        //                 .reduce(0,(c,e) -> (c+e));
        // System.out.println(result);

//(or)



    }

}
