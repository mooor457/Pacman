import controller.GameController;
import model.GameModel;
import view.GamePanel;
import view.GameView;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameModel gameModel = new GameModel();
            GamePanel gamePanel = new GamePanel(gameModel);
            GameView gameView = new GameView(gamePanel);
            new GameController(gameModel, gameView);
        });
    }
}
