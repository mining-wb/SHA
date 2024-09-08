package sanguosha.gitfirst;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import sanguosha.gitfirst.front.VisualCard;

import java.io.IOException;

public class SanGuoShaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SanGuoShaApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
//
//        AnchorPane anchorPane = new AnchorPane();
//        Scene scene = new Scene(anchorPane,500,500);
//        VisualCard card = new VisualCard();
//        Canvas canvas = card.getCanvas();
//        canvas.setLayoutX(200);
//        canvas.setLayoutY(200);
//        anchorPane.getChildren().add(canvas);
//        stage.setScene(scene);
//        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}