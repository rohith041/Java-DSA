package ArrayAndArrayList;

public class EvenDigits {
    public static void main(String[] args) {
        int[] nums = {12,345,2,6,7896};

        System.out.println(findNumbers(nums));
    }
    public static int findNumbers(int[] nums) 
    {
        int c = 0;
        for(int num : nums)
        {
            if(even(num))
                c++;
        }
        return c;
    }
    static boolean even(int num) 
    {
      int numofDigits = digit(num);
      
      return numofDigits % 2 == 0;
    }
    static int digit(int num){
        int count = 0;
        while(num > 0){
            count ++;
            num /=10;
        }
        return count;

    }
}

