package application;

public class InvalidAlignmentException extends Exception {
	private static final long serialVersionUID = 1L;
	String string;
	
	public InvalidAlignmentException(String string) {
		super();
		this.string = string;
	}
}