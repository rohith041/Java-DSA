
import java.util.ArrayList;
import java.util.List;


public class SubSet {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        List<List<Integer>> ans = usingIteration(arr);
        for (List<Integer> list : ans) {
            System.out.println(list);
        }
    }

    static List<List<Integer>> usingIteration(int arr[]) {

        List<List<Integer>> outer = new ArrayList<>();

        // start with an empty subset
        outer.add(new ArrayList<>());

        for (int num : arr) {
            int n = outer.size();
            for (int i = 0; i < n; i++) {
                // create a copy of the current subset
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num); // add current number to it
                outer.add(internal); // add new subset to result
            }
        }
        return outer;
    }

    static List<List<Integer>> SubSetDuplicate(int[] arr){

        List<List<Integer>> outer = new ArrayList<>();

        outer.add(new ArrayList<>());

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {
            
            start =0;

            // if current and previous element are same then , start = end + 1;

            if(i > 0 && arr[i] == arr[i-1]){
                start = end + 1;
            }
            end = outer.size() - 1;
            int n = outer.size();
            for (int j = start; j < n; j++) {
                List<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(i);
                outer.add(internal);
            }
            
        }
        return outer;
    }
}