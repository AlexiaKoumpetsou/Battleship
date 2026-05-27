package application;

import java.util.ArrayList;
import java.util.List;

import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;


/**
* The Board class implements the boards that players of the Battleship game 
* have to place their ships on and mark their and their enemy's shots
*  
* It was created for Multimedia Technology Course's Lab
* 
* @author  Alexia Eirini Koumpetsou (AlexiaKoumpetsou)
* @version 1.0
* @since   2021-03-05 
*/
public class Board extends Parent {
	private VBox rows = new VBox();
    private boolean enemyBoard;
    protected int ships = 5;
    
    
    /**
    * Class constructor specifying whether this is an enemy board or not
    * and the action that should be made when someone clicks a cell of the
    * board.
    * 
    * @param enemy   true if this is an enemy board, false otherwise
    * @param handler the handler that makes the desirable action
    */
    public Board(boolean enemy, EventHandler<? super MouseEvent> handler) {
        enemyBoard = enemy;
        for (int x = 0; x < 10; x++) {
            HBox row = new HBox();
            for (int y = 0; y < 10; y++) {
                Cell cell = new Cell(x, y, this);
                cell.setOnMouseClicked(handler);
                row.getChildren().add(cell);
            }
            rows.getChildren().add(row);
        }
        getChildren().add(rows);
    }
	
    
    /**
	 * This method checks whether the point/cell that lies in the given combination 
	 * of row and column of the board is within the borders of the board.
	 * 
	 * @param  x the number of row
	 * @param  y the number of column
	 * @return   true if the cell is within the borders, false otherwise
	 */
	public boolean isValidPoint(double x, double y) {
        return x > -1 && x < 10 && y > -1 && y < 10;
    }

	
	/**
	 * This method returns the reference to the cell that lies in the given 
	 * combination of row and column of the board.
	 * 
	 * @param  x the number of row
	 * @param  y the number of column
	 * @return   the reference to the Cell
	 */
    public Cell getCell(int x, int y) {
        return (Cell)((HBox)rows.getChildren().get(x)).getChildren().get(y);
    }
	
    
    /**
	 * This method returns an 1D array with the references to all the neighboring 
	 * cells of the cell that lies in the given combination of row and column of
	 * the board.
	 * 
	 * @param  x the number of row
	 * @param  y the number of column
	 * @return   the array with all the (references to the) neighbors
	 */
	public Cell[] getNeighbors(int x, int y) {
		List<Cell> neighbors = new ArrayList<Cell>();
		if (x > 0) neighbors.add(getCell(x - 1, y));
		if (x < 9) neighbors.add(getCell(x + 1, y));
		if (y > 0) neighbors.add(getCell(x, y - 1));
		if (y < 9) neighbors.add(getCell(x, y + 1));
        return neighbors.toArray(new Cell[0]);
    }
	
	
	/**
	 * This method checks whether a ship can be placed or not in the sequence of cells that starts with
	 * the cell that lies in the given combination of row and column of the board. If it can't, an
	 * exception is thrown
	 * 
	 * @param  ship               	   the reference to the ship
	 * @param  x     			  	   the number of row
	 * @param  y     			  	   the number of column
	 * @return       			  	   true if the ship can be placed. Otherwise, an exception is thrown
	 * @throws OversizeException  	   if the ship, starting from the given cell, reaches out of the
	 * 								   board's limits (and thus can not be placed)
	 * @throws OverlapTilesException   if the ship, starting from the given cell, overlaps with
	 * 								   another, already placed ship (and thus can not be placed)
	 * @throws AdjacentTilesException  if the ship, starting from the given cell, becomes adjacent
	 * 								   to another, already placed ship (and thus can not be placed)
	 */
    public boolean canPlaceShip(Ship ship, int x, int y) throws OversizeException, OverlapTilesException, AdjacentTilesException {
        int length = ship.getLength();
        
        if (ship.getAlignment() == 1) {
            for (int i = y; i < y + length; i++) {
                if (!isValidPoint(x, i)) throw new OversizeException(ship);

                Cell cell = getCell(x, i);
                if (cell.ship != null) throw new OverlapTilesException(ship, cell.ship);
			}
			for (int i = y; i < y + length; i++) {
                for (Cell neighbor : getNeighbors(x, i)) 
                    if (neighbor.ship != null) throw new AdjacentTilesException(ship, neighbor.ship);
            }
        }
        else {
			for (int i = x; i < x + length; i++) {
                if (!isValidPoint(i, y)) throw new OversizeException(ship);

                Cell cell = getCell(i, y);
                if (cell.ship != null) throw new OverlapTilesException(ship, cell.ship);
			}
			for (int i = x; i < x + length; i++) {
                for (Cell neighbor : getNeighbors(i, y)) 
                    if (neighbor.ship != null) throw new AdjacentTilesException(ship, neighbor.ship);
            }
        }
        return true;
    }
	
    
    /**
	 * This method places the given ship in the sequence of cells that starts with the cell that lies
	 * in the given combination of row and column of the board. If it can't be placed, an exception
	 * is thrown
	 * 
	 * @param  ship               	   the reference to the ship
	 * @param  x     			  	   the number of row
	 * @param  y     			  	   the number of column
	 * @throws OversizeException  	   if the ship, starting from the given cell, reaches out of the
	 * 								   board's limits (and thus can not be placed)
	 * @throws OverlapTilesException   if the ship, starting from the given cell, overlaps with
	 * 								   another, already placed ship (and thus can not be placed)
	 * @throws AdjacentTilesException  if the ship, starting from the given cell, becomes adjacent
	 * 								   to another, already placed ship (and thus can not be placed)
	 */
	public void placeShip(Ship ship, int x, int y) throws OversizeException, OverlapTilesException, AdjacentTilesException {
        if (canPlaceShip(ship, x, y)) {
            int length = ship.getLength();
			Cell cell;
			
            for (int i = x, j = y; i < x + length && j < y + length; i++, j++) {
                if (ship.getAlignment() == 1) 
                	cell = getCell(x, j);
				else 
					cell = getCell(i, y);
                
                cell.ship = ship;
                
                if (!enemyBoard) {
                    cell.setFill(Color.WHITE);
                    cell.setStroke(Color.GREEN);
                }
            }
        }
	}
}