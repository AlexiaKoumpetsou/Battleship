package application;

public class OversizeException extends Exception {
	private static final long serialVersionUID = 1L;
	Ship ship;

	public OversizeException(Ship ship) {
		super();
		this.ship = ship;
	}
}