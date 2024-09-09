package sanguosha.gitfirst;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

import java.io.IOException;
import java.util.ArrayList;

public class SanGuoShaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        new Game();
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("game-view.fxml"));
        //FXMLLoader fxmlLoader = new FXMLLoader(SanGuoShaApplication.class.getResource("Test.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();


//        AnchorPane anchorPane = new AnchorPane();
//        Scene scene = new Scene(anchorPane,500,500);
//        VisualCard card = new VisualCard();
//        Canvas canvas = card.getCanvas();
//        canvas.setLayoutX(200);
//        canvas.setLayoutY(200);
//        anchorPane.getChildren().add(canvas);
//        stage.setScene(scene);
//        stage.show();
       // Player p1 = new Player();
     //   p1.getPhases().StartPhases(p1);

    }

    public static void main(String[] args) {

        launch();
//        new Game();
//        System.out.println("hello java!");
//        ArrayList<Card> list= Game.getCardList();
//        System.out.println(list.size());
//        for (Card card : list) {
//            System.out.println(card.getPath());
//        }
    }
}