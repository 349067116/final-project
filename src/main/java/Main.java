import zero.App;
import zero.ui.Label;
import zero.ui.Button;
import zero.ui.Column;

public class Main extends App {
    
    private int score = 0;
    private Player player;

    @Override
    public void settings() {
        size(800, 500);
        padding(20);
        title("The Great Breakfast Escape");
    }

    //title screen

    public void setup() {
        showTitleScreen();
    }

    private void showTitleScreen() {
        Label title = new Label("BREAKFAST ESCAPE");
        Label instructions = new Label("You're a piece of toast trying to escape the kitchen!");
        Label controls = new Label("Move: A/D or Arrow Keys | Jump: W or Arrow Up");
        Button startButton = new Button("Start Game");
        startButton.onClick(() -> startGame());

        Column menu = new Column(20, title, instructions, controls, startButton);
        show(menu);
    }

    private void startGame() {
        score = 0;
        player = new Player(35, 408);
        
        Label gameTitle = new Label("The Kitchen.");
        Label player = new Label("Your character: TOAST");
        Label scoreLabel = new Label("Score: " + score);
        Label message = new Label("Your adventure is about to begin! Good luck!");

        Button backButton = new Button("Back to Title Screen");
        backButton.onClick(() -> showTitleScreen());

        Column gameScreen = new Column(20, gameTitle, player, scoreLabel, message, backButton);
        show(gameScreen);
    }
    public static void main(String[] args) {
        launch(args);
    }
}