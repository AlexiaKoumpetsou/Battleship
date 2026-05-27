package application;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextInputDialog;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {
	
	private boolean running;
	private int enemyX, enemyY, dir, step; 
    private int shipsToPlace[] = new int[5];
	private String plInput = "", enInput = "";
	private Text whoPlaysFirst;
	protected EventHandler<ActionEvent> event1, event2, event3, event7;
	
    protected Player player, enemy;
    private GuiController gc;


	public static void main(String[] args) {
        launch(args);
    }

	@Override
	public void start(Stage primaryStage) throws Exception {
		player = new Player(new Board(false, event -> { return; }));
		enemy = new Player(new Board(true, event -> { Cell cell = (Cell) event.getSource(); playerMove(cell); }));

		gc = new GuiController(primaryStage);
		
		running = false;
		enemyX = enemyY = -1;
		dir = step = 1;				         //dir = direction: 1 for up, 2 for down, 3 for right, 4 for left
        
        event1 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
				try {
					start(primaryStage);
				} catch (Exception exc) {
					exc.printStackTrace();
				}
            } 
        };
		event2 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
				TextInputDialog dialog = new TextInputDialog();
				dialog.setTitle("MediaLab Battleship");
				dialog.setHeaderText("Player input file format: player_SCENARIO-ID.txt\n");
				dialog.setContentText("Please enter SCENARIO-ID:");

				Optional<String> result = dialog.showAndWait();
				if (result.isPresent()) {
					plInput = "player_" + result.get() + ".txt";
					
					TextInputDialog dialog2 = new TextInputDialog();
					dialog2.setTitle("MediaLab Battleship");
					dialog2.setHeaderText("Enemy input file format: enemy_SCENARIO-ID.txt\n");
					dialog2.setContentText("Please enter SCENARIO-ID:");

					Optional<String> result2 = dialog2.showAndWait();
					if (result2.isPresent()) {
						enInput = "enemy_" + result2.get() + ".txt";
					}
				}
            }
        };
		event3 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
                System.exit(0);
            } 
        };
        event7 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
            	if(!running) return;
            	
            	List<String> choices = new ArrayList<>();
            	for (int i = 0; i < 10; i++)
            		choices.add(String.valueOf(i)); 
            	
            	String x = gc.selectCell("Please select a row", "Select row", choices);
            	if (x != null) {
            		String y = gc.selectCell("Please select a column", "Select column", choices);
            		if(y != null)
            			playerMove(enemy.board.getCell(Integer.parseInt(x), Integer.parseInt(y)));
            	}
            } 
        };
		
        gc.createContent(primaryStage, this);
		
		if (plInput != "" && enInput != "") {
			if (shipPlacement(player.board, plInput) && shipPlacement(enemy.board, enInput)) {
				int turn = new Random().nextInt(2);
				
				if (turn == 1) 
					whoPlaysFirst = new Text("You play first!");
				else 
					whoPlaysFirst = new Text("You play second!");
				
				gc.statistics(player.board.ships, enemy.board.ships, whoPlaysFirst, enemy, player);
				
				running = true;
				if (turn == 0) enemyMove();
			}
		}
	}
	
	private void enemyMoveThread() {
		Thread thread = new Thread(new Runnable() {
			@Override
			public void run() {
				Runnable updater = new Runnable() {
					@Override
					public void run() {
						enemyMove();
					}
				};
				try {
					Thread.sleep(300);
				} catch (InterruptedException ex) {}
				Platform.runLater(updater);
			}
		});
		thread.setDaemon(true);
		thread.start();
	}
	
	private void changeStepDir() {
		if (step == 1) {
			dir = (dir + 1)%4;
			if (dir == 0) dir = 4;
		}
		else {
			step = 1;
			if (dir%2 == 1) dir += 2;
			dir--;
		}
	}

    private void enemyMove() {
		while (player.board.ships > 0 && enemy.shots > 0) {
			Cell cell = player.board.getCell(0, 0);
			
			if (enemyX == -1 && enemyY == -1) {
				boolean cont = false;
				
				enemyX = new Random().nextInt(10);
				enemyY = new Random().nextInt(10);
				
				cell = player.board.getCell(enemyX, enemyY);
				
				if (cell.wasShot) {
					enemyX = enemyY = -1;
					continue;
				}
				
				for (Cell neighbor : player.board.getNeighbors(enemyX, enemyY)) 
					if (neighbor.ship != null && neighbor.wasShot) {
						cont = true;
						enemyX = enemyY = -1;
						break;
					}
				
				if (cont) continue;
				step = 0;
			}
			else {
				switch(dir) {
					case 1:
						if (!player.board.isValidPoint(enemyX - step, enemyY)) {
							changeStepDir();
							continue;
						}
						cell = player.board.getCell(enemyX - step, enemyY);
						break;
					case 2:
						if (!player.board.isValidPoint(enemyX + step, enemyY)) {
							changeStepDir();
							continue;
						}
						cell = player.board.getCell(enemyX + step, enemyY);
						break;
					case 3:
						if (!player.board.isValidPoint(enemyX, enemyY + step)) {
							changeStepDir();
							continue;
						}
						cell = player.board.getCell(enemyX, enemyY + step);
						break;
					case 4:
						if (!player.board.isValidPoint(enemyX, enemyY - step)) {
							changeStepDir();
							continue;
						}
						cell = player.board.getCell(enemyX, enemyY - step);
						break;
				}
				
				int count = 0;
				for (Cell neighbor : player.board.getNeighbors(cell.x, cell.y)) 
					if (neighbor.ship != null && neighbor.wasShot)
						count++;
				
				if (cell.wasShot || count != 1) {
					changeStepDir();
					continue;
				}
			}
			
			Ship ship = cell.shoot();
			enemy.shots--;
			
			enemy.index = (enemy.index + 1)%5;
			enemy.fivePreviousShots[enemy.index][0] = "(" + cell.x + "," + cell.y + ")";
			
			if (ship == null) {
				enemy.fivePreviousShots[enemy.index][1] = "Miss";
				
				if (step == 0) 
					enemyX = enemyY = -1;
				else 
					changeStepDir();
			}
			else {
				enemy.fivePreviousShots[enemy.index][1] = "Hit";
				enemy.fivePreviousShots[enemy.index][2] = ship.getName();
				
				enemy.successfulShots++;
				enemy.points += ship.getPoints();
				
				if (ship.getLife() > 0) {
					step++;
					if (ship.getLife() == ship.getLength() - 1) 
						gc.sinkingPopups("Enemy hit " + ship.getName(), "TOMATO", 1130);
				}
				else {
					enemy.points += ship.getBonus();
					enemyX = -1;
					enemyY = -1;
					gc.sinkingPopups("Enemy sank " + ship.getName(), "TOMATO", 1130);
				}
			}
			
			gc.statistics(player.board.ships, enemy.board.ships, whoPlaysFirst, enemy, player);
			
            if (player.board.ships == 0) 
				gc.statistics(player.board.ships, enemy.board.ships, new Text("YOU LOSE!"), enemy, player);
			else if (enemy.shots == 0 && player.shots == 0) {
				if (player.points > enemy.points) 
					gc.statistics(player.board.ships, enemy.board.ships, new Text("YOU WIN!"), enemy, player);
				else if (player.points < enemy.points)
					gc.statistics(player.board.ships, enemy.board.ships, new Text("YOU LOSE!"), enemy, player);
				else 
					gc.statistics(player.board.ships, enemy.board.ships, new Text("IT'S A TIE!"), enemy, player);
			}
			running = true;
			break;
		}
	}

	private void playerMove(Cell cell) {
		if (!running || enemy.board.ships == 0 || player.shots == 0 || cell.wasShot) return;
		
		Ship ship = cell.shoot();
		player.shots--;
		
		player.index = (player.index + 1)%5;
		player.fivePreviousShots[player.index][0] = "(" + cell.x + "," + cell.y + ")";
		
		if (ship == null) 
			player.fivePreviousShots[player.index][1] = "Miss";
		else {
			player.successfulShots++;
			player.points += ship.getPoints();
			
			player.fivePreviousShots[player.index][1] = "Hit";
			player.fivePreviousShots[player.index][2] = ship.getName();
			
			if (ship.getLife() > 0) {
				enemy.shipState[ship.getShip_id() - 1] = "Hit";
				if (ship.getLife() == ship.getLength() - 1) 
					gc.sinkingPopups("You hit " + ship.getName(), "CHARTREUSE", 255);
			}
			else {
				player.points += ship.getBonus();
				enemy.shipState[ship.getShip_id() - 1] = "Sunk";
				gc.sinkingPopups("You sank " + ship.getName(), "CHARTREUSE", 255);
			}
		}
		
		gc.statistics(player.board.ships, enemy.board.ships, whoPlaysFirst, enemy, player);
		
		
        if (enemy.board.ships == 0) 
			gc.statistics(player.board.ships, enemy.board.ships, new Text("YOU WIN!"), enemy, player);
		else if (player.shots == 0) {			
			if (enemy.shots == 0) {
				if (player.points > enemy.points)
					gc.statistics(player.board.ships, enemy.board.ships, new Text("YOU WIN!"), enemy, player);
				else if (player.points < enemy.points) 
					gc.statistics(player.board.ships, enemy.board.ships, new Text("YOU LOSE!"), enemy, player);
				else 
					gc.statistics(player.board.ships, enemy.board.ships, new Text("IT'S A TIE!"), enemy, player);	
			}
			else 
				enemyMoveThread();
		}
        else 
			enemyMoveThread();
		
		running = false;
	}
    
	private boolean shipPlacement(Board board, String filename) {
    	shipsToPlace[0] = shipsToPlace[1] = shipsToPlace[2] = shipsToPlace[3] = shipsToPlace[4] = 0;
    	int total = 0;
    	
    	try {
    		FileInputStream file = new FileInputStream("medialab/" + filename); 			
    		Scanner scanner = new Scanner(file);
    		
    		while(scanner.hasNextLine()) {  
    			String[] values = scanner.nextLine().split(",");
    			int id = Integer.parseInt(values[0]), alignment = Integer.parseInt(values[3]), x = Integer.parseInt(values[1]), y = Integer.parseInt(values[2]);
    			
    			if (alignment != 1 && alignment != 2) {
    				scanner.close(); 
    				throw new InvalidAlignmentException(values[0]);
    			}
    			if (id == 1 || id == 2 || id == 3 || id == 4 || id == 5) {
    				if (++shipsToPlace[id - 1] != 1) {
    					scanner.close(); 
    					throw new InvalidCountException();
    				}
    				board.placeShip(new Ship(id, alignment), x, y);
    			}
    			else {
    				scanner.close(); 
    				throw new InvalidShipIDException();
    			}
    			total++;
    		}
    		if (total != 5) {
    			scanner.close(); 
    			throw new InvalidCountException();
    		}
    		scanner.close(); 
    		return true;
    	}
    	catch(FileNotFoundException e) { 
    		gc.exceptionAlert("FileNotFoundException occured, load input files again and then click Start button from Application Menu", e.getMessage() + "\nInput files format: player_SCENARIO-ID.txt, enemy_SCENARIO-ID.txt\n");
    		return false;
    	}
    	catch(OversizeException e) {  
    		gc.exceptionAlert("OversizeException occured, load input files again and then click Start button from Application Menu", e.ship.getName() + " (ship with ID = " + String.valueOf(e.ship.getShip_id()) + ") out of board limits, please check your input provided at " + filename);
    		return false;
    	}	
    	catch(OverlapTilesException e) {  
    		gc.exceptionAlert("OverlapTilesException occured, load input files again and then click Start button from Application Menu", e.ship1.getName() + " (ship with ID = " + String.valueOf(e.ship1.getShip_id()) + ") and " + e.ship2.getName() + " (ship with ID = " + String.valueOf(e.ship2.getShip_id()) + ") overlap, please check your input provided at " + filename);
    		return false;
    	}	
    	catch(AdjacentTilesException e) { 
    		gc.exceptionAlert("AdjacentTilesException occured, load input files again and then click Start button from Application Menu", e.ship1.getName() + " (ship with ID = " + String.valueOf(e.ship1.getShip_id()) + ") and " + e.ship2.getName() + " (ship with ID = " + String.valueOf(e.ship2.getShip_id()) + ") are adjacent, please check your input provided at " + filename);
    		return false;
    	}
    	catch(InvalidCountException e) { 
    		gc.exceptionAlert("InvalidCountException occured, load input files again and then click Start button from Application Menu", "You have to place exactly one ship of each type, please check your input provided at " + filename);
    		return false;
    	}
    	catch(InvalidShipIDException e) { 
    		gc.exceptionAlert("InvalidShipIDException occured, load input files again and then click Start button from Application Menu", "Valid Ship IDs: 1, 2, 3, 4, 5, please check your input provided at " + filename);
    		return false;
    	}
    	catch(InvalidAlignmentException e) { 
    		gc.exceptionAlert("InvalidAlignmentException occured, load input files again and then click Start button from Application Menu", "Ship with ID: " + e.string + " has invalid alignment, please check your input provided at " + filename);
    		return false;
    	}
    	catch(Exception e) { 
    		gc.exceptionAlert("Exception occured, load input files again and then click Start button from Application Menu", e.getMessage() +", please check your input provided at " + filename);
    		return false;
    	}
    }
}