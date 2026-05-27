package application;

public class Player {
	protected int index = 0;
	protected int points = 0;
	protected int shots = 40;
	protected int successfulShots = 0;
	
	protected String[][] fivePreviousShots = new String[5][3];
	protected String shipState[] = new String[] {"Intact", "Intact", "Intact", "Intact", "Intact"};
	
	protected Board board;
	
	
	public Player(Board board) {
		this.board = board;
		for (int i = 0; i < 5; i++) 
			for (int j = 0; j < 3; j++) 
				fivePreviousShots[i][j] = "-";
	}
	
	
	public int getShots() {
		return shots;
	}
	
	
	public void setShots(int shots) {
		this.shots = shots;
	}
}