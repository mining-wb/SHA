
package sanguosha.gitfirst;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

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
        Stage stage = (Stage)toGame.getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(SanGuoShaApplication.class.getResource("game-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage gameStage = new Stage();
        gameStage.setScene(scene);
        gameStage.setTitle("三国杀");
        stage.close();
        gameStage.show();
    }

}
