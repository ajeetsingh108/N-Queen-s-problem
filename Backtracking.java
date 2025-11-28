import java.util.List;
import java.util.ArrayList;

public class Backtracking {
  public static void main(String[] args) {
    Backtracking obj = new Backtracking();
    List<List<String>> solutions = obj.solveNQueens(4); // you can change N

    System.out.println("Total solutions: " + solutions.size());
    for (List<String> board : solutions) {
        for (String row : board) {
            System.out.println(row);
        }
        System.out.println();
    }
}
  public boolean isSafe(int row, int col, char[][] board ){
    //horizontal check
    for(int j=0; j<board.length; j++ ){
      if(board[row][j] == 'Q'){
        return false;
      }
    }
    // vertical check
    for(int i= 0; i<board.length; i++){
      if(board[i][col] == 'Q'){
        return false;
      }
    }
    //upper left check
    int r = row;
    for(int c = col; c>=0 && r>=0; c--, r--){
      if(board[r][c] == 'Q'){
        return false;
      }
    }

    //upper right check
    r=row;
    for(int c = col; c<board.length && r>=0; r--, c++){
      if(board[r][c] == 'Q'){
        return false;
    }
  }
    //lower left check
    r = row;
    for(int c = col; c>=0 && r<board.length; r++,c-- ){
      if(board[r][c] == 'Q'){
        return false;
      }
    }
    //lower right check
    for(int c=col; c<board.length && r<board.length; c++, r++){
      if(board[r][c] == 'Q'){
        return false;
      }
    }
    return true;
}
public void saveBoard(char board[][], List<List<String>> allBoards){
  String row ="";
  List<String> newBoard = new ArrayList<>();

  for(int i = 0; i<board.length; i++){
    row = "";
    for(int j = 0; j<board[0].length; j++){
      if(board [i][j] == 'Q')
          row += 'Q';
        else 
          row += '.';
    }
    newBoard.add(row);
  }

  allBoards.add(newBoard);
}

  //using for recursion
  public void helper(char board[][], List<List<String>> allBoards, int col ){
    if(col == board.length){
      saveBoard(board,allBoards);
      return;
    }
  // positions where Queens can be placed
  for(int row = 0; row<board.length; row++){
    if(isSafe(row,col,board)){
      board[row][col] = 'Q';
      helper(board,allBoards, col+1);
      board[row][col] = '.';
      }
    }
  }
  //solution in the form of array list
  public List<List<String>> solveNQueens(int n){
      List<List<String>> allBoards = new ArrayList<>();
  //2D array Chess board
  char [][] board = new char[n][n];

  helper(board , allBoards, 0);
  return allBoards;
  }
}