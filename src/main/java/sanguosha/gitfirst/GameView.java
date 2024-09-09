package sanguosha.gitfirst;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GameView {
    @FXML
    private ImageView showCardImage;
    @FXML
    private ImageView backgroundImage;
    @FXML
    private StackPane cancel;
    @FXML
    private Label cancelLabel;
    @FXML
    private Label cardNum;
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
    public void addListener() {
        playerCard1.getChildren().addListener(new ListChangeListener<Node>() {
            @Override
            public void onChanged(Change<? extends Node> change) {
                ObservableList<Node> views = playerCard1.getChildren();
                System.out.println("子节点数量改变");
                if (views.size() > 5) {
                    int size = views.size();
                    Platform.runLater(() -> {
                        for (int i = 0; i < views.size(); i++) {
                            // 计算新的 translateX 值
                            double newTranslateX = (i - 1) * -(size*7); // 例如，每个图像向右偏移 30 像素
                            views.get(i).setTranslateX(newTranslateX);
                        }
                        playerCard1.requestLayout(); // 请求重新布局
                    });
                }
            }
        });
    }
    public void initialize() {
        System.out.println("已进入游戏界面");
        backgroundImage.setImage(new Image(SanGuoShaApplication.class.getResource("images/ol_bg.jpg").toString()));
        palyerImage1.setImage(new Image(SanGuoShaApplication.class.getResource("images/张飞.png").toString()));
        palyerImage2.setImage(new Image(SanGuoShaApplication.class.getResource("images/赵云.png").toString()));
        palyerImage3.setImage(new Image(SanGuoShaApplication.class.getResource("images/关羽.png").toString()));

        // 添加监听器
        addListener();

        // 直接对 playerCard1.getChildren() 进行操作
        ObservableList<Node> is = playerCard1.getChildren();
        for (Node i : is) {
            ((ImageView) i).setImage(new Image(SanGuoShaApplication.class.getResource("images/杀_J_4.png").toString()));
        }

        // 创建新的 ImageView 并添加到 playerCard1
        ImageView tmp = new ImageView(new Image(SanGuoShaApplication.class.getResource("images/杀_J_4.png").toString()));
        tmp.setFitHeight(180);
        tmp.setPreserveRatio(true);
        playerCard1.getChildren().add(tmp);

        // 创建用于移动的 ImageView
        ImageView move = new ImageView(tmp.getImage());
        move.setFitWidth(200);
        move.setPreserveRatio(true);

        // 获取 move 的初始位置
        Bounds moveBounds = tmp.localToScene(tmp.getBoundsInLocal());
        move.setLayoutX(moveBounds.getMinX());
        move.setLayoutY(moveBounds.getMinY());

        // 将 move 添加到 rootPane
        rootPane.getChildren().add(move);

        // 获取 showCardImage 在场景中的位置
        Bounds showCardBounds = showCardImage.localToScene(showCardImage.getBoundsInLocal());

        // 创建平移动画
        TranslateTransition translateTransition = new TranslateTransition(Duration.seconds(2), move);
        translateTransition.setFromX(move.getLayoutX());
        translateTransition.setFromY(move.getLayoutY());
        translateTransition.setToX(showCardBounds.getMinX() + (showCardBounds.getWidth() / 2) - (move.getFitWidth() / 2)); // 目标 X 坐标
        translateTransition.setToY(showCardBounds.getMinY() + (showCardBounds.getHeight() / 2) - (move.getFitHeight() / 2)); // 目标 Y 坐标
        translateTransition.play();
    }
}