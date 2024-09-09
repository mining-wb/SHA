package sanguosha.gitfirst;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import sanguosha.gitfirst.JavaBean.Card;

import java.util.ArrayList;

public class GameView {
    @FXML
    private ScrollPane scrollPane;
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
    private boolean selected;
    private Card selectedCard;
    private ImageView nowImage;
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
                System.out.println(rootPane.getWidth());
                System.out.println(rootPane.getMaxWidth());
                if (views.size() > 5) {
                    int size = views.size();
                    Platform.runLater(() -> {
                        for (int i = 0; i < views.size(); i++) {
                            HBox.setHgrow( views.get(i), Priority.ALWAYS);
                            // 计算新的 translateX 值
                            double newTranslateX = 155*(i - 1) * -(1-5.0/size); // 例如，每个图像向右偏移 30 像素
                            views.get(i).setTranslateX(newTranslateX);
                        }
                        rootPane.setPrefWidth(1334);
                        rootPane.requestLayout();
                        playerCard1.requestLayout(); // 请求重新布局
                    });
                }
            }
        });
    }

    public void addCard(Card card) {
        String path = card.getPath();
        // 临时创建一个照片
        path = "images/杀_J_4.png";
        ImageView imageView = new ImageView(new Image(SanGuoShaApplication.class.getResource(path).toString()));
        imageView.setPreserveRatio(true);
        imageView.setFitHeight(180);

        // 添加到 playerCard1
        playerCard1.getChildren().add(imageView);

        // 为 imageView 添加鼠标点击事件
        imageView.setOnMouseClicked(event -> {
            selectedCard = card;
            ObservableList<Node> list = playerCard1.getChildren();
            for (Node node : list) {
                if(node!=imageView)
                {
                    node.setOpacity(0.6);
                }
            }
            nowImage  = imageView;
            imageView.setOpacity(1);
            vertify.setOpacity(1);
            selected = true;

        });
    }

    public void doCard(Card card, Bounds moveBounds) {

    }
    public void initialize() {
        vertify.setOpacity(0.6);
        showCardImage.setImage(new Image(SanGuoShaApplication.class.getResource("images/杀_J_4.png").toString()));
        rootPane.setMaxWidth(1334);
         System.out.println("已进入游戏界面");
        backgroundImage.setImage(new Image(SanGuoShaApplication.class.getResource("images/ol_bg.jpg").toString()));
        palyerImage1.setImage(new Image(SanGuoShaApplication.class.getResource("images/张飞.png").toString()));
        palyerImage2.setImage(new Image(SanGuoShaApplication.class.getResource("images/赵云.png").toString()));
        palyerImage3.setImage(new Image(SanGuoShaApplication.class.getResource("images/关羽.png").toString()));

        // 添加监听器
        addListener();

        // 确保 rootPane 可以接收键盘事件
        rootPane.setFocusTraversable(true);

        // 添加键盘事件监听器
        root.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.A) {
                // 触发 addCard 方法
                Card card = new Card("sha", true, "12", "diamond"); // 创建一个新的 Card 对象
                addCard(card); // 调用 addCard 方法
            }
        });

        // 请求焦点
        rootPane.requestFocus();
    }

    /**
     * 玩家按下取消回合后触发的方法
     * @param mouseEvent 鼠标事件，可以不管
     */
    public void nextPlayer(MouseEvent mouseEvent) {

    }

    /**
     * 玩家确认手牌的使用对象后发生的方法
     * @param mouseEvent
     */
    public void vertifyTarget(MouseEvent mouseEvent) {
        if(selected)
        {
            ImageView imageView = nowImage;
            ImageView move = new ImageView(imageView.getImage());
            move.setFitHeight(180);
            move.setPreserveRatio(true);

            // 鑾峰彇鍘熷�嬩綅缃�
            Bounds moveBounds = imageView.localToScene(imageView.getBoundsInLocal());
            move.setLayoutX(moveBounds.getMinX());
            move.setLayoutY(moveBounds.getMinY());

            // 灏� move 娣诲姞鍒� rootPane
            rootPane.getChildren().add(move);

            // 鑾峰彇 showCardImage 鍦ㄥ満鏅�涓�鐨勪綅缃�
            Bounds showCardBounds = showCardImage.localToScene(showCardImage.getBoundsInLocal());
// 鍒涘缓骞崇Щ鍔ㄧ敾
            TranslateTransition translateTransition = new TranslateTransition(Duration.seconds(1), move);

// 璁剧疆鍒濆�嬩綅缃�
            translateTransition.setFromX(move.getTranslateX());
            translateTransition.setFromY(move.getTranslateY());

// 璁剧疆鐩�鏍囦负鍥哄畾鐨勭粷瀵逛綅缃� (X = 554.41552734375, Y = 77.0)
            translateTransition.setToX(574.41552734375 - move.getLayoutX());
            translateTransition.setToY(77.0 - move.getLayoutY());

// 鎾�鏀惧姩鐢�
            translateTransition.play();

// 鍦ㄥ姩鐢荤粨鏉熷悗鎵撳嵃鍗＄墖绉诲姩鍚庣殑浣嶇疆淇℃伅
            translateTransition.setOnFinished(e -> {
                // 鎵撳嵃鍗＄墖鐨� TranslateX 鍜� TranslateY
                System.out.println("绉诲姩缁撴潫锛屽崱鐗囨渶缁堜綅缃�:");
                System.out.println("TranslateX: " + move.getTranslateX());
                System.out.println("TranslateY: " + move.getTranslateY());

                // 浣跨敤 localToScene 鎵撳嵃绉诲姩鍚庡湪鍦烘櫙涓�鐨勭粷瀵逛綅缃�
                Bounds finalBounds = move.localToScene(move.getBoundsInLocal());
                System.out.println("缁濆�逛綅缃�: X = " + finalBounds.getMinX() + ", Y = " + finalBounds.getMinY());

                // 鍔ㄧ敾缁撴潫鍚庡彲浠ラ€夋嫨绉婚櫎鍗＄墖
                rootPane.getChildren().remove(nowImage);
            });

            ObservableList<Node> list = playerCard1.getChildren();
            for (Node node : list) {
                node.setOpacity(1);
            }
            selected = false;
            selectedCard = null;
            nowImage = null;
            vertify.setOpacity(0.6);
        }
    }
}