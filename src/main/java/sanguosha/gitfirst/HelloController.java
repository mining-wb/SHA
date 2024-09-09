
package sanguosha.gitfirst;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import sanguosha.gitfirst.logic.Sanguosha.Game;

import java.io.IOException;

public class HelloController {
    @FXML
    private Button toGame;

    @FXML
    private Label welcomeText;

    @FXML
    void onHelloButtonClick(ActionEvent event) {
        System.out.println("hello!");
    }

    @FXML
    void start(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SanGuoShaApplication.class.getResource("game-view.fxml"));
        Parent root = fxmlLoader.load();
        GameView gameView = fxmlLoader.getController();

        // 确保 gameView 不为 null

            gameView.addListener();


        Scene scene = new Scene(root,1334,750);
        Stage gameStage = new Stage();
        gameStage.setScene(scene);
        gameStage.setTitle("三国杀");
        gameStage.setResizable(false);
        Stage stage = (Stage) toGame.getScene().getWindow();
        stage.close();
        gameStage.show();
    }

}
