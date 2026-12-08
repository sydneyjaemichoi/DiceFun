// This is the lesson starter code. You can change the lesson's instructions by editing instructions.md
import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;


public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

//Game variables
int player1Score = 0;
int player2Score = 0;
int currentPlayer =1;
int round = 1;
int currentRoll = 0;
boolean hasRolled = false;

//creates two dice
Die die1 = new Die();
Die die2 = new Die();

//Arrays for the 9 buttons and their underlying tiles
Button[] buttons = new Button[9];
Tile[] tiles = new Tile[9];

    @Override
    public void start(Stage stage) {

        VBox screen = new VBox(15);
        screen.setAlignment(Pos.CENTER);

        //Title and status labels
        Label title = new Label("Shut the Box V2.0");
        Font bigFont = Font.font("Arial", 20);
        title.setFont(bigFont);

        Label roundNum = new Label("Round: 1/5");

        Label playing = new Label("Player 1");
        playing.setFont(bigFont);

        Label p1Score = new Label("Player 1 Score: 0");
        p1Score.setFont(bigFont);

        Label p2Score = new Label("Player 2 Score: 0");
        p2Score.setFont(bigFont);

        Label rolled = new Label("You rolled: ");
        rolled.setFont(bigFont);

        //Displayed the rolled dice values
        TextField dice = new TextField("");
        dice.setMaxWidth(70);
        dice.setFont(bigFont);
        dice.setEditable(false);

        //creates and displays the 9 tile buttons
        HBox buttonBox = new HBox(25);
        buttonBox.setAlignment(Pos.CENTER);
        for (int i =0; i < buttons.length; i++){
            buttons[i] = new Button(String.valueOf(i+1));
            buttons[i].setFont(bigFont);
            buttonBox.getChildren().add(buttons[i]);
            tiles[i] = new Tile(i + 1);
        }

        //Allows players to select and deselect buttons before locking in their answer
        for (int i = 0; i < buttons.length;i++){
            int index = i;
            buttons[i].setOnAction (e-> {
                //ignores clicks if the player hasn't rolled or if the tile is already shut
                if(!hasRolled || tiles[index].isShut()){
                    return;
                }
                // Allows a tile to change between selected and desected, and highlights the selected buttons
                tiles[index].selectionTime();
                if (tiles[index].isSelected()){
                    buttons[index].setStyle("-fx-background-color: red;");
                }else{
                    buttons[index].setStyle("");
                }
            });
        }

        //Row of control buttons
        HBox actions = new HBox(25);
        actions.setAlignment(Pos.CENTER);
        Button roll = new Button("Roll Dice");
        Button select = new Button("Lock in");
        Button finish = new Button("Finish");

        // Roll dice buttons: rolls 1 or 2 depending on which tile buttons remain open
        roll.setOnAction(e -> {
            if(hasRolled){
                return; // prevents another roll if the current roll is still there and players choices are not locked in
            }
            // if 6,7,8 tiles are all shut, then only roll 1 die
            if(tiles[6].isShut() && tiles[7].isShut() && tiles[8].isShut()){
                die1.roll();
                currentRoll = die1.getValue();
                dice.setText(die1.toString());
            }else{
                //roll both dice and find the sum of their values   
                die1.roll();
                die2.roll();
                currentRoll = die1.getValue() + die2.getValue();
                dice.setText(die1 + "+" + die2);
            }
            hasRolled = true;

        });

        //Lock in button: Chekcs if the selected tiles match the dice roll sum and shuts them
        select.setOnAction(e -> {
            if(!hasRolled){
                return;
            }
            //Adds up the value of the currently selected tiles
            int sum = 0;
            for (int i = 0; i < tiles.length; i++){
                if (tiles[i].isSelected()){
                    sum += tiles[i].getValue();
                }
            }
            //Only lock in the choiced is the selected tiles are equal to the dice value(s)
            if (sum == currentRoll){
                for (int i = 0; i < tiles.length; i++){
                    if (tiles[i].isSelected()){
                        tiles[i].shut();
                        buttons[i].setDisable(true);
                        buttons[i].setStyle("");
                    }
                }
                hasRolled = false;
                dice.setText("");

                //Checks if every tile on the board is shut
                boolean allShut = true;
                for (int i = 0; i < tiles.length; i++){
                    if (!tiles[i].isShut()){
                        allShut = false;
                    }
                }
                //Tells player if they cleared the board
                if(allShut){
                    playing.setText("Player " + currentPlayer + " wins! Click Finish");
                    roll.setDisable(true);
                }
            }
        });
        //Finish buttons: calculated points, switches players and tracks the rounds
        finish.setOnAction( e-> {
            int score = 0;
            for(int i = 0; i < tiles.length; i++){
                if(!tiles[i].isShut()){
                    score += tiles[i].getValue();
                }
            }
            if (currentPlayer == 1){
                //Adds up player 1's total score after each round
                player1Score += score;
                p1Score.setText("Player 1 Score: "+ player1Score);

                // Resets all the tile buttons for player 2's turn
                for (int i = 0; i < tiles.length; i++){
                    tiles[i].reset();
                    buttons[i].setDisable(false);
                    buttons[i].setStyle("");
                }

                //Switches current player to player 2
                currentPlayer = 2;
                hasRolled = false;
                roll.setDisable(false);
                select.setDisable(false);
                dice.setText("");
                playing.setText("Player 2");
                
            } else{
                //Adds up player 2's total score after each round
                player2Score += score;
                p2Score.setText("Player 2 Score: "+ player2Score);

                // If there are less than 5 rounds completed, continue to the next round
                if (round < 5){
                    round++;
                    roundNum.setText("Round: "+ round + "/5");
                //Resets all the tile buttons for player 1's turn
                for (int i = 0; i < tiles.length; i++){
                    tiles[i].reset();
                    buttons[i].setDisable(false);
                    buttons[i].setStyle("");
                }
                //switches current player to player 1
                currentPlayer = 1;
                hasRolled = false;
                roll.setDisable(false);
                select.setDisable(false);
                finish.setDisable(false);
                dice.setText("");
                playing.setText("Player 1");
            }else{
                //Once round 5 is complete: Lock all the controls and declare the winner
                for (int i = 0; i < tiles.length; i++){
                    buttons[i].setDisable(true);
                }
                roll.setDisable(true);
                select.setDisable(true);
                finish.setDisable(true);

                //Compare total scores to decide the winner
                if (player1Score < player2Score){
                    playing.setText("Player 1 Wins!");
                }else if (player2Score < player1Score){
                    playing.setText("Player 2 Wins!");
                } else{
                    playing.setText("It's a Tie!");
                }
             }
            }
        });


//Adds all the container and controls and displays the stage 
        actions.getChildren().addAll(roll,select, finish);
        screen.getChildren().addAll(title,roundNum, playing, p1Score, p2Score, buttonBox, rolled,dice, actions);
        
        Scene scene = new Scene(screen, 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}