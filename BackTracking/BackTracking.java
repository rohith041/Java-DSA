
import java.util.ArrayList;
import java.util.Arrays;

public class BackTracking {
    public static void main(String[] args) {
        boolean[][] arr = {
            {true , true , true},
            {true , true , true},
            {true , true , true}
        };
        allpaths("", arr, 0, 0);
        System.out.println(allpaths1("", arr, 0, 0));


        int[][] path = new int[arr.length][arr[0].length];
        allPathPrint("", arr, 0, 0, path, 1);
    }



    
    static void allpaths(String p , boolean[][] maze , int r , int c){
        if(r == maze.length - 1 && c == maze[0].length - 1){
            System.out.println(p);
            return;
        }

        if(maze[r][c] == false){
            return;
        }

        // we are considering the below part in the path
        // as we considering make it false
        maze[r][c] = false;

        if(r < maze.length - 1){
            allpaths(p + 'D', maze, r + 1, c);
        }
        if(c < maze[0].length - 1){
            allpaths(p + 'R', maze, r, c + 1);
        }
        if(r > 0){
            allpaths(p + 'U', maze, r - 1, c);
        }
        if(c > 0){
            allpaths(p + 'L', maze, r , c - 1);
        }

        // here the function is over
        //  so we have to make back the changes which are changed in this call

        maze[r][c] = true;
    }



    static ArrayList<String> allpaths1(String p , boolean[][] maze , int r , int c){
        if(r == maze.length - 1 && c == maze[0].length -1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();

        if(maze[r][c] == false){
            return list;
        }

        maze[r][c] = false;            //mark the visited element as false

        if(r < maze.length - 1){
            list.addAll(allpaths1(p + 'D', maze, r + 1, c));
        }
        if(c < maze[0].length - 1){
            list.addAll(allpaths1(p + 'R', maze, r , c + 1));
        }
        if(r > 0){
            list.addAll(allpaths1(p + 'U', maze, r - 1, c));
        }
        if(c > 0){
            list.addAll(allpaths1(p + 'L', maze, r, c - 1));
        }

        maze[r][c] = true;               // unmark
 
        return list;
    }

    static void allPathPrint(String p, boolean[][] maze , int r , int c , int[][] path , int step){
        if(r == maze.length - 1 && c == maze[0].length - 1){
            for(int[] arr : path){
                path[r][c] =step;   
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();            
        }
        
        if(maze[r][c] == false){
            return;
        }

        maze[r][c] = false;
        path[r][c] = step;

        if(r < maze.length - 1){
            allPathPrint(p + 'D', maze, r + 1, c, path, step + 1);
        }
        if(c < maze[0].length - 1){
            allPathPrint(p + "R", maze, r, c + 1, path, step + 1);
        }
        if(r > 0){
            allPathPrint(p + 'U', maze, r - 1, c, path, step + 1);
        }
        if(c > 0){
            allPathPrint(p + 'L', maze, r, c - 1, path, step +1);
        }

        maze[r][c] = false;
        path[r][c] = 0;
    }
}
