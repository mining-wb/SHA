package sanguosha.gitfirst.login;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MainAppWindow {
    private VBox mainPane;

    public MainAppWindow() {
        mainPane = new VBox();
        mainPane.setAlignment(Pos.CENTER);
        mainPane.setSpacing(20);

        Label welcomeLabel = new Label("Welcome to the Main Application");
        mainPane.getChildren().add(welcomeLabel);
    }

    public VBox getMainPane() {
        return mainPane;
    }
}
