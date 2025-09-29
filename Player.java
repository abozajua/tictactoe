package tictactoe;
import cs15.prj.ticTacToeSupport.CS15TicTacToeBoard;
import cs15.prj.ticTacToeSupport.CS15TicTacToeController;
import cs15.prj.ticTacToeSupport.CS15TicTacToePlayer;

/**
 * This is the Player class.
 */
public class Player implements CS15TicTacToePlayer {
    private CS15TicTacToeBoard newBoard;
    private CS15TicTacToeController newController;
    private String Symbol;

    /**
     * The constructor of the Player. Defines all the parameters each player
     * is going to have and communicate with.
     */
    public Player(String symbol, CS15TicTacToeBoard newBoard, CS15TicTacToeController newController) {
        this.Symbol = symbol;
        this.newBoard = newBoard;
        this.newController = newController;
    }

    /**
     * This method is called automatically when a user clicks an
     * untaken square of the tic-tac-toe board.
     *
     * Gets the row and column, marks it with the designated letter,
     * and tells the controller that their turn is finished.
     */
    @Override
    public void selectSquare(int row, int col){
        this.newBoard.squareAt(row, col).markSquare(this.getSymbol());
        this.newController.setControllerMessage("Player " + this.getSymbol() + " finished their turn!");
        this.newController.finishedTurn();
    }

    /**
     * This accessor method returns the symbol of each player in
     * the methods where it is called.
     */
    public String getSymbol() {
        return this.Symbol;
    }

}
