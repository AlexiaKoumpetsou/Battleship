package application;

public class Ship {
	private int alignment;
	private int bonus;
	private int length;
	private int life;
	private int points;
	private int ship_id;
	private String name;
	
	
	public Ship (int id, int alignment) {
		ship_id = id;
		this.alignment = alignment;
		
		switch(ship_id) {
			case 1:
				length = life = 5;
				points = 350;
				bonus = 1000;
				name = "Carrier";
				break;
			case 2:
				length = life = 4;
				points = 250;
				bonus = 500;
				name = "Battleship";
				break;
			case 3:
				length = life = 3;
				points = 100;
				bonus = 250;
				name = "Cruiser";
				break;
			case 4:
				length = life = 3;
				points = 100;
				bonus = 0;
				name = "Submarine";
				break;
			case 5:
				length = life = 2;
				points = 50;
				bonus = 0;
				name = "Destroyer";
		}
	}
	
	
	public int getAlignment() {
		return alignment;
	}


	public int getBonus() {
		return bonus;
	}


	public int getLength() {
		return length;
	}


	public int getLife() {
		return life;
	}


	public String getName() {
		return name;
	}


	public int getPoints() {
		return points;
	}


	public int getShip_id() {
		return ship_id;
	}


	public void setAlignment(int alignment) {
		this.alignment = alignment;
	}


	public void setBonus(int bonus) {
		this.bonus = bonus;
	}


	public void setLength(int length) {
		this.length = length;
	}


	public void setLife(int life) {
		this.life = life;
	}


	public void setPoints(int points) {
		this.points = points;
	}


	public void setShip_id(int ship_id) {
		this.ship_id = ship_id;
	}


	public void setName(String name) {
		this.name = name;
	}
	
	public void hit() { 
		life--; 
	}
}