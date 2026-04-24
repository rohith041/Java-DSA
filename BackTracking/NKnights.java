public class NKnights {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board  = new boolean[n][n];
        knight(board, 0 ,0, 4);
    }
    static void knight(boolean[][] board , int row ,int col , int knights){
        if(knights == 0){
            dispaly(board);
            System.out.println();
            return;
        }

        if(row == board.length){
            return;
        }
        
        // if col reaches end of the board try for the next line
        if(col == board.length){
            knight(board, row + 1, 0, knights);
            return;
        }
        if(isSafe(board , row , col)){
            board[row][col] = true;
            knight(board, row, col + 1, knights - 1);
            board[row][col] = false;
        }
        //  if not palced move forword without decreasing knights because we are not placing it
        knight(board, row, col + 1, knights);

    }
    private static boolean isSafe(boolean[][] board, int row, int col) {
        if(isValid( board, row -1 , col -2) == true){
            if(board[row][col] == true){
                return false;
            }
        }

        if(isValid( board, row -1, col -2) == true){
            if(board[row][col] == true){
                return false;
            }
        }

        if(isValid( board, row -2 , col -1) == true){
            if(board[row][col] == true){
                return false;
            }
        }

        if(isValid( board, row -2, col -1) == true){
            if(board[row][col] == true){
                return false;
            }
        }
        return true;
    }

    static  boolean isValid(boolean[][] board , int row ,int col){
        if(row >= 0 && row < board.length && col >= 0 && col < board.length){
            return true;
        }
        return false;
    }
    private static void dispaly(boolean[][] board) {
        for(boolean[] row : board){
            for(boolean element :row){
                if(element == true){
                    System.out.print("K");
                }else{
                    System.out.print("X");
                }
            }
            System.out.println();
        }
    }
}
