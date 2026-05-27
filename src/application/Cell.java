package application;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
* The Cell class implements the square cells of the board
*  
* It was created for Multimedia Technology Course's Lab
* 
* @author  Alexia Eirini Koumpetsou (AlexiaKoumpetsou)
* @version 1.0
* @since   2021-03-05 
*/
public class Cell extends Rectangle {
    protected int x, y;
    protected Board board;
    protected Ship ship = null;
    protected boolean wasShot = false;
    
    
    /**
     * Class constructor specifying the coordinates of the cell (row
     * and column) and the board that this cell belongs to
     * 
     * @param x     the number of row
     * @param y 	the number of column
     * @param board the board that this cell belongs to
     */
    public Cell(int x, int y, Board board) {
        super(28, 28);
        this.x = x;
        this.y = y;
        this.board = board;
        setFill(Color.LIGHTBLUE);
        setStroke(Color.BLACK);
    }
    
    
    /**
	 * This method implements the shot to a cell. The wasShot boolean 
	 * field of the cell becomes true and if the cell contained a ship,
	 * it hits it (decreasing the number of the board's ships if necessary)
	 * and colors it red. Otherwise, it colors it black without any further
	 * actions
	 * 
	 * @return the reference to the ship that was hit and null if the cell
	 * 		   did not contain any ship
	 */
    public Ship shoot() {
        wasShot = true;
        
        if (ship != null) {
            ship.hit();
            if (ship.getLife() == 0)
                board.ships--;
            setFill(Color.RED);
            return ship;
        }
        
		setFill(Color.BLACK);
		return null;
    }
}