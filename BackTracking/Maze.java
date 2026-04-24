
import java.util.ArrayList;

public class Maze {
    public static void main(String[] args) {
        System.out.println(count(4, 3));
        path("", 3, 3);
        System.out.println(path1("", 3, 3));
        System.out.println(diagonalPath("", 3, 3));
        System.out.println(diagonalPathCount(3, 3));

        boolean[][] board = {
            {true , true, true},
            {true , false, true},
            {true , true, true}
        };
        pathWithObstacles("", board, 0, 0);
        System.out.println(pathWithObstaclesList("", board, 0, 0));
    }

    static int count(int r , int c){
        if(r == 1 || c == 1){
            return 1;
        } 

        int left = count(r - 1, c);
        int right = count(r, c - 1 );

        return left + right;
    }

    static void path(String p , int r , int c){
        if(r == 1 && c == 1){                                   // Here r and c  should be equal to 1 b-coz we want to print the entire path    
            System.out.println(p);
            return;
        }
        if(r > 1){
            path(p + 'D', r - 1, c );
        }
        if(c > 1){
            path( p + 'R', r , c - 1);
        }
    }
    static  ArrayList<String> path1(String p , int r , int c){
        if(r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();
        if(r > 1){
            list.addAll(path1(p + 'D', r - 1, c));
        }
        if(c > 1){
            list.addAll(path1(p + 'R', r, c - 1));
        }
        return list;
    }

    static ArrayList<String>  diagonalPath(String p, int r , int c){
        if(r == 1 && c == 1){
            ArrayList<String> list =  new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list =  new ArrayList<>();
        if(r > 1){
            list.addAll(diagonalPath(p + 'V', r - 1, c));
        }
        if(r > 1 && c > 1){
            list.addAll(diagonalPath( p + 'D', r - 1 , c - 1));
        }        
        if(c > 1)
        {
            list.addAll(diagonalPath(p + 'H', r, c - 1));
        }
        return list;
    }

    static  int diagonalPathCount(int r , int c){
        if(r == 1 || c == 1){
            return 1;
        }

        int left = diagonalPathCount(r - 1 , c);
        int diag = diagonalPathCount(r - 1 , c - 1);
        int right = diagonalPathCount(r, c - 1);

        return left + diag + right;
    }
    static void pathWithObstacles(String p , boolean[][] maze, int r , int c){
        if(r == maze.length - 1 && c == maze[0].length - 1){                  //here we are starting the index from 0, 0 not from last 
            System.out.println(p);
            return;
        }

        if(maze[r][c] == false){
            return;
        }

        if(r < maze.length - 1){
            pathWithObstacles(p + 'D', maze, r + 1, c);
        }
        if(c < maze[0].length - 1){
            pathWithObstacles(p + 'R', maze, r, c + 1);
        }
    }
    static ArrayList<String> pathWithObstaclesList(String p , boolean[][] maze, int r, int c){
        if(r == maze.length - 1 && c == maze[0].length - 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

       ArrayList<String> list = new ArrayList<>();
        if(maze[r][c] == false){
            return list;
        }
        if(r < maze.length - 1){
            list.addAll(pathWithObstaclesList(p + 'D', maze, r + 1, c));
        }
        if(c < maze[0].length - 1){
            list.addAll(pathWithObstaclesList(p + 'R', maze, r , c + 1));
        }
        return list;
    }

    

    
}
 