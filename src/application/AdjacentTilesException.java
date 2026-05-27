package application;

public class AdjacentTilesException extends Exception {
	private static final long serialVersionUID = 1L;
	public Ship ship1, ship2;

	public AdjacentTilesException (Ship ship1, Ship ship2) {
		super();
		this.ship1 = ship1;
		this.ship2 = ship2;
	}
}