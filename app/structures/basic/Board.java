package structures.basic;
import utils.BasicObjectBuilders;

import java.util.ArrayList;

public class Board {
    // create an empty 2D array list
    ArrayList<ArrayList<Tile>> gameBoard;
    int col = 9;
    int row = 5;

    public Board() {
        gameBoard = new ArrayList<>();
        // initialise 2D list with empty rows
        for (int i = 0; i < row; i++) {
            gameBoard.add(new ArrayList<>());
        } // populate list
        for (int i = 0; i < row; i++)
            for (int j = 0; j < col; j++) {
                gameBoard.get(i).add(BasicObjectBuilders.loadTile(j, i));
            }
    }
    // getter for gameBoard
    public ArrayList<ArrayList<Tile>> getGameBoard() {
        return gameBoard;
    }

    public int getCols() {
        return col;
    }

    public int getRows() {
        return row;
    }

    // checks if tiles are in or out of bounds
    private boolean isInBounds(int r, int c) {
        if (c > col || c < 0){
            return false;
        }
        if (r > row || r < 0){
            return false;
        }
        return true;
    }
}
