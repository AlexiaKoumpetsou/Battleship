package application;

import java.util.List;
import java.util.Optional;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class GuiController {
	BorderPane root = new BorderPane();
	Stage stage;
	HBox hbox;
	
	public GuiController(Stage stage) {
		this.stage = stage;
	}
	
	public void createContent(Stage primaryStage, Main main) {
        root.setPrefSize(1100, 600);
		
		Text text1 = new Text("Enemy Board");
		text1.setStyle("-fx-font: 20 arial;");
		Text text2 = new Text("0       1       2       3       4       5       6       7       8       9");
		Text text3 = new Text("My Board");
		text3.setStyle("-fx-font: 20 arial;");
		Text text4 = new Text("0       1       2       3       4       5       6       7       8       9");
		Text text5 = new Text("0       1       2       3       4       5       6       7       8       9");
		text5.setRotate(90);
		Text text6 = new Text("0       1       2       3       4       5       6       7       8       9");
		text6.setRotate(90);

		text2.setX(240); text2.setY(223);
		text4.setX(592); text4.setY(223);
		text5.setX(80);  text5.setY(388);
		text6.setX(432); text6.setY(388);
		
        VBox vbox1 = new VBox(30, text1, main.enemy.board);
        vbox1.setAlignment(Pos.CENTER);
		VBox vbox2 = new VBox(30, text3, main.player.board);
        vbox2.setAlignment(Pos.CENTER);
		hbox = new HBox(55, vbox1, vbox2);
		hbox.setAlignment(Pos.CENTER);
		root.getChildren().addAll(text2, text4, text5, text6);
        
		statistics(0, 0, new Text("Load input files and then click Start button from Application Menu!"), main.enemy, main.player);
		
		EventHandler<ActionEvent> event4 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
            	enemyShipsPopup(main.enemy.shipState);
            } 
        };
		EventHandler<ActionEvent> event5 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
            	fivePreviousShots(main.player, 237);
            } 
        };
		EventHandler<ActionEvent> event6 = new EventHandler<ActionEvent>() { 
            public void handle(ActionEvent e) { 
            	fivePreviousShots(main.enemy, 1112);
            } 
        };
		
		Menu[] menus = new Menu[2];
        menus[0] = new Menu("Application");
        menus[1] = new Menu("Details");

        MenuItem[] menuItemsFile = new MenuItem[3];
        menuItemsFile[0] = new MenuItem("Start");
        menuItemsFile[1] = new MenuItem("Load input files");
        menuItemsFile[2] = new MenuItem("Exit application");
        menuItemsFile[0].setOnAction(main.event1);
        menuItemsFile[1].setOnAction(main.event2);
        menuItemsFile[2].setOnAction(main.event3);
        menus[0].getItems().addAll(menuItemsFile);

        MenuItem[] menuItemsFile2 = new MenuItem[3];
        menuItemsFile2[0] = new MenuItem("Enemy Ships");
        menuItemsFile2[1] = new MenuItem("Player Shots");
        menuItemsFile2[2] = new MenuItem("Enemy Shots");
        menuItemsFile2[0].setOnAction(event4); 
        menuItemsFile2[1].setOnAction(event5); 
        menuItemsFile2[2].setOnAction(event6);
        menus[1].getItems().addAll(menuItemsFile2);

        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(menus);
        menuBar.useSystemMenuBarProperty().set(true);
        root.setTop(menuBar);
        
        Button button = new Button("Select cell to shoot");
		button.setOnAction(main.event7);
		HBox hbox1 = new HBox(button);
		hbox1.setAlignment(Pos.CENTER);
		BorderPane.setMargin(hbox1, new Insets(0, 0, 20, 0));
		root.setBottom(hbox1);
		
		Scene scene = new Scene(root);
        primaryStage.setTitle("MediaLab Battleship");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
	
	public void statistics(int x, int y, Text text5, Player enemy, Player player) {
		int enPerc = 0, plPerc = 0, enShots = 40 - enemy.shots, plShots = 40 - player.shots;
		
		if (enShots != 0) 
			enPerc = 100*enemy.successfulShots/enShots;
		if (plShots != 0) 
			plPerc = 100*player.successfulShots/plShots;
		
		Text text1 = new Text("My points: " + String.valueOf(player.points) + "\nEnemy points: " + String.valueOf(enemy.points));
		Text text2 = new Text("My active ships: " + String.valueOf(x) + "\nEnemy's active ships: " + String.valueOf(y));
		Text text3 = new Text("My remaining shots: " + String.valueOf(player.shots) + "\nEnemy's remaining shots: " + String.valueOf(enemy.shots));
		Text text4 = new Text("My percentage of successful shots: " + String.valueOf(plPerc) + "%\nEnemy's percentage of successful shots: " + String.valueOf(enPerc) + "%");
		text5.setStyle("-fx-font: 34 arial;");
		
		HBox hbox1 = new HBox(20, text1, text2, text3, text4);
		HBox hbox2 = new HBox(text5);
		hbox1.setAlignment(Pos.CENTER);
		hbox2.setAlignment(Pos.CENTER);
		VBox vbox = new VBox(30, hbox2, hbox1, hbox);
		root.setCenter(vbox);
		BorderPane.setMargin(vbox, new Insets(20, 0, 0, 0));		
	}
	
	public void exceptionAlert(String string1, String string2) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
		alert.setTitle("MediaLab Battleship");
		alert.setHeaderText(string1);
		alert.setContentText(string2);
		alert.showAndWait();
	}
	
	public String selectCell(String string1, String string2, List<String> choices) {
		ChoiceDialog<String> dialog = new ChoiceDialog<>("0", choices);
    	dialog.setTitle("MediaLab Battleship");
    	dialog.setHeaderText(string1);
    	dialog.setContentText(string2);
    	Optional<String> result = dialog.showAndWait();
    	if (result.isPresent()) return result.get();
    	else return null;
	}
	
	public void sinkingPopups(String string, String color, int x) {
		Popup popup = new Popup();
		Label label = new Label(string);
		
		label.setStyle(" -fx-background-color: " + color + "; -fx-font: 15 arial;");	
		label.setMinWidth(80); 
        label.setMinHeight(50); 
		label.setAlignment(Pos.CENTER);
		popup.setX(x); 
		popup.setY(415);
		popup.getContent().add(label);
		popup.setAutoHide(true); 
		if (!popup.isShowing()) 
			popup.show(stage); 
	}
	
	public void fivePreviousShots(Player player, int x) {
		int index = player.index;
		Popup popup = new Popup();
		
		String string = "Shot of 1 round before:\n" +
					    "    Target cell coordinates: " + player.fivePreviousShots[index][0] + "\n" + 
					    "    Shot outcome: " + player.fivePreviousShots[index][1];
		
		if (player.fivePreviousShots[index][1] == "Hit") 
			string += "\n        Ship type: " + player.fivePreviousShots[index][2];
		
		string += "\n\n";
		
		for (int i = index - 1, j = 2; j < 6; i--, j++) {
			int k = (i+5)%5;
			
			string += "Shot of " + String.valueOf(j) + " rounds before:\n" +
					  "    Target cell coordinates: " + player.fivePreviousShots[k][0] + "\n" + 
					  "    Shot outcome: " + player.fivePreviousShots[k][1];
			
			if (player.fivePreviousShots[k][1] == "Hit") 
				string += "\n        Ship type: " + player.fivePreviousShots[k][2];
			
			string += "\n\n";
		}
		
		Label label = new Label(string);
		label.setStyle(" -fx-background-color: AQUAMARINE;"); 
		label.setMinWidth(180); 
        label.setMinHeight(350); 
		label.setAlignment(Pos.CENTER);
		popup.setX(x); 
		popup.setY(235);
		popup.getContent().add(label);
		popup.setAutoHide(true); 
		if (!popup.isShowing()) 
            popup.show(stage);
	}
	
	public void enemyShipsPopup(String shipState[]) {
		Popup popup = new Popup();
		Label label = new Label("Carrier: " + shipState[0] + 
								"\nBattleship: " + shipState[1] + 
								"\nCruiser: " + shipState[2] + 
								"\nSubmarine: " + shipState[3] + 
								"\nDestroyer: " + shipState[4]);
		
		label.setStyle(" -fx-background-color: GOLD;"); 
		label.setMinWidth(150); 
        label.setMinHeight(120); 
		label.setAlignment(Pos.CENTER);
		popup.setX(255); 
		popup.setY(360);
		popup.getContent().add(label);
		popup.setAutoHide(true); 
		if (!popup.isShowing()) 
            popup.show(stage); 
	}
}