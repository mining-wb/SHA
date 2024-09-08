package sanguosha.gitfirst;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class GameView {

    @FXML
    private ImageView backgroundImage;

    @FXML
    private StackPane cancel;

    @FXML
    private Label cancelLabel;

    @FXML
    private Label cardNum;

    @FXML
    private ImageView i1;

    @FXML
    private ImageView i2;

    @FXML
    private ImageView i3;

    @FXML
    private ImageView i4;

    @FXML
    private ImageView i5;

    @FXML
    private Label info1;

    @FXML
    private Label info2;

    @FXML
    private Label info3;

    @FXML
    private ImageView palyerImage1;

    @FXML
    private ImageView palyerImage2;

    @FXML
    private ImageView palyerImage3;

    @FXML
    private HBox playerCard1;

    @FXML
    private StackPane root;

    @FXML
    private AnchorPane rootPane;

    @FXML
    private HBox skillBox;

    @FXML
    private StackPane statusTip;

    @FXML
    private ImageView tipImage;

    @FXML
    private Label tipLabel;

    @FXML
    private StackPane vertify;

    @FXML
    private Label vertifyLabel;

    @FXML
    void closeInfo1(MouseEvent event) {
        info1.setVisible(false);
    }

    @FXML
    void closeInfo2(MouseEvent event) {
        info2.setVisible(false);
    }

    @FXML
    void closeInfo3(MouseEvent event) {
        info3.setVisible(false);
    }

    @FXML
    void showInfo1(MouseEvent event) {
        info1.setVisible(true);
    }

    @FXML
    void showInfo2(MouseEvent event) {
        info2.setVisible(true);
    }

    @FXML
    void showInfo3(MouseEvent event) {
        info3.setVisible(true);
    }

    public void initialize()
    {
        System.out.println("已进入游戏界面");
        backgroundImage.setImage(new Image(SanGuoShaApplication.class.getResource("image/background/ol_bg.jpg").toString()));
        palyerImage1.setImage(new Image(SanGuoShaApplication.class.getResource("image/character/ahuinan.jpg").toString()));
        palyerImage2.setImage(new Image(SanGuoShaApplication.class.getResource("image/character/ahuinan.jpg").toString()));
        palyerImage3.setImage(new Image(SanGuoShaApplication.class.getResource("image/character/ahuinan.jpg").toString()));
        ObservableList<Node> is = playerCard1.getChildren();
        for (Node i : is) {
            ((ImageView)i).setImage(new Image(SanGuoShaApplication.class.getResource("image/character/ahuinan.jpg").toString()));
        }
    }
}
