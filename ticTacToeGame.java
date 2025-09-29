package tictactoe;
import cs15.prj.ticTacToeSupport.CS15TicTacToeGame;
import cs15.prj.ticTacToeSupport.CS15TicTacToeBoard;
import cs15.prj.ticTacToeSupport.CS15TicTacToeController;
import javafx.scene.paint.Color;

/**
 * This is the ticTacToeGame class.
 *
 * The top-level class that instanced the classes to get the board to show up.
 */
public class ticTacToeGame implements CS15TicTacToeGame {
    CS15TicTacToeBoard newBoard = new CS15TicTacToeBoard();
    CS15TicTacToeController newController = new CS15TicTacToeController();

    /**
     * The constructor of the PongGame. The players are
     * initialized here.
     */
    public ticTacToeGame() {
        newController.setControllerMessage("Select a square to start playing!");
        Player Player1 = new Player("X",newBoard, newController);
        Player Player2 = new Player("O",newBoard, newController);
        newController.addPlayer(Player1);
        newController.addPlayer(Player2);

    }

    /**
     * This method is called automatically when a user clicks a square
     * of the tic-tac-toe board that has already been taken
     * (it has already a player icon in the square).
     *
     * Flashes a color and activates a message to tell the user to try again.
     */
    @Override
    public void invalidSquareChosen(int row, int col) {
        this.newBoard.squareAt(row, col).flashColor(Color.FIREBRICK);
        this.newController.setControllerMessage("Square chosen has already been taken! Try again.");
    }

    /**
     * This method is called automatically when the entire board
     * is filled but no player has won.
     *
     * Activates a message to tell the round result.
     */
    @Override
    public void	noWinner() {
        this.newController.setControllerMessage("It's a tie!");
    }

    /**
     * This method is called automatically when one player has won the game
     * by choosing three squares in a row.
     *
     * Highlights the winning squares and activates a message
     * to tell who wins.
     */
    @Override
    public void	playerWins() {
        String winner = ((Player) newController.getWinningPlayer()).getSymbol();
        this.newBoard.highlightWinningSquares(Color.MEDIUMPURPLE);
        this.newController.setControllerMessage("Player " + winner + " wins!");
    }

    /**
     * This method is called automatically when the "restart" button is pressed.
     *
     * Clears the highlights and symbols and activates the message
     * to start playing again.
     */
    @Override
    public void	restartGame() {
        this.newBoard.clearHighlights();
        this.newBoard.clearSymbols();
        this.newController.playAgain();
        this.newController.setControllerMessage("Select a square to start playing!");

    }

}