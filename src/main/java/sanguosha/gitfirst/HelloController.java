package sanguosha.gitfirst;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Button bt;

    @FXML
    private Label lb;

    @FXML
    void click(ActionEvent event) {
        lb.setVisible(true);
    }

}
