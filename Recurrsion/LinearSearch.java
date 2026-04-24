
import java.util.ArrayList;

public class LinearSearch {
    public static void main(String[] args) {
        int[]  arr = {3,2,1,18,9};
        int[]  arr2 = {3,2,1,18,18,9};
        int[]  arr3 = {3,2,1,18,18,18,18,9};

        int target = 18;

        System.out.println(search(arr, target, 0));
        System.out.println(returnIndex(arr, target, 0));
        System.out.println(searchFromLast(arr, target, arr.length-1));
        System.out.println(searchFromLast(arr2, target, arr.length-1));
        searchForAllTargets(arr3, target, 0);
        System.out.println(list);
       
        ArrayList<Integer> ans = returnindices(arr3, target, 0, new ArrayList<>());
        System.out.println(ans);
        // System.out.println(returnIndices2(arr3, target, 0));
    }

    static boolean search(int[] arr , int target , int index){

        if(index > arr.length - 1){
            return false;
        }

        return arr[index] == target || search(arr, target, index + 1);
    }
    static int returnIndex(int[] arr  , int target , int index){

        if(index > arr.length -1){
            return -1;
        }

        if(arr[index] == target){
            return index;
        }
        return returnIndex(arr, target, index + 1);
    }

    static int searchFromLast(int[] arr, int target , int index){

        if(index < 0){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        else{
            return searchFromLast(arr, target, index - 1);
        }
    }


    static ArrayList<Integer> list = new ArrayList<>();
    static void searchForAllTargets(int[] arr, int target , int index){

        
        if(index > arr.length - 1){
            return ;
        }

        if(arr[index] == target){
            list.add(index);
        }

        searchForAllTargets(arr, target, index + 1);
    }



    // if we dont want to create arrlist outside the method then pass it in argumrnt and return list


    static ArrayList<Integer> returnindices(int[] arr, int target , int index ,  ArrayList<Integer> list){

        if(index > arr.length - 1){
            return list;
        }


        if(arr[index] == target){
            list.add(index);
        }

        return returnindices(arr, target, index + 1 ,list);
        
    }

    
    // static  ArrayList<Integer> returnIndices2(int[] arr, int target , int index ){

    //     ArrayList<Integer>  list = new ArrayList<>();

    //     if(index > arr.length - 1){
    //         return list;
    //     }

    //     if(arr[index] == target){
    //         list.add(index);
    //     }
    //     ArrayList<Integer> IndicesofBelowFunctions = returnIndices2(arr, target, index + 1);

    //     list.addAll( IndicesofBelowFunctions);

    //     return list;
    // }

}