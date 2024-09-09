package sanguosha.gitfirst;

import javafx.animation.PauseTransition;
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
import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

import java.util.ArrayList;

public class GameView {
    // 以下为FXML注入的UI控件
    @FXML
    private ScrollPane scrollPane;
    @FXML
    private Label choice2;
    @FXML
    private Label choice3;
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
    private Label playerHp1;
    // 以下为状态标志和相关变量
    private boolean selected;
    private Card selectedCard;
    private ImageView nowImage;
    private boolean inPhase;
    private boolean isDoPhase;
    private int currentPhaseID;
    private boolean inShaPhase;
    private Player target;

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

    // 添加监听器
    public void addListener() {
        Player player = Game.getPlayerArr()[1]; // 确保你获取的是正确的 Player 实例

        System.out.println("Initial HP: " + player.getNowHp());

        player.nowHpProperty().addListener((observable, oldValue, newValue) -> {
            // 当 nowHp 发生变化时更新 playerHp1 的文本
            System.out.println("HP changed: Old Value = " + oldValue + ", New Value = " + newValue);
            playerHp1.setText("HP: " + newValue.toString());
        });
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
                else
                {
                    Platform.runLater(() -> {
                        for (int i = 0; i < views.size(); i++) {
                           views.get(i).setTranslateX(0);
                        }
                        rootPane.setPrefWidth(1334);
                        rootPane.requestLayout();
                        playerCard1.requestLayout(); // 请求重新布局
                    });
                }

            }
        });
    }

    // 添加卡牌到界面
    public void addCard(Card card) {
        String path = card.getPath();
        System.out.println(path);
        // 临时创建一个图像
        ImageView imageView = new ImageView(new Image(SanGuoShaApplication.class.getResource(path).toString()));
        imageView.setPreserveRatio(true);
        imageView.setFitHeight(180);

        // 添加到 playerCard1
        playerCard1.getChildren().add(imageView);

        // 为 imageView 添加鼠标点击事件
        imageView.setOnMouseClicked(event -> {
            inShaPhase=false;
            cancel.setDisable(false);
            vertify.setDisable(false);
            selectedCard = card;
            System.out.println("select:" + card.getName());
            ObservableList<Node> list = playerCard1.getChildren();
            for (Node node : list) {
                if(node!=imageView) {
                    node.setOpacity(0.6);
                }
            }
            nowImage  = imageView;
            imageView.setOpacity(1);
            if(inPhase) {
                vertify.setOpacity(1);
            }
            selected = true;
        });
    }

    // 初始化界面
    public void initialize() {
        for (Card card : Game.getPlayerArr()[1].getPlayerCard()) {
            addCard(card);
        }
        choice2.setVisible(false);
        choice3.setVisible(false);
        playerHp1.setText("HP: " + Game.getPlayerArr()[1].getNowHp());

        inPhase =true;
        addListener();
        vertify.setOpacity(0.6);
        showCardImage.setImage(new Image(SanGuoShaApplication.class.getResource("images/杀_J_4.png").toString()));
        rootPane.setMaxWidth(1334);
        System.out.println("已进入游戏界面");
        backgroundImage.setImage(new Image(SanGuoShaApplication.class.getResource("images/ol_bg.jpg").toString()));
        palyerImage1.setImage(new Image(SanGuoShaApplication.class.getResource("images/张飞.png").toString()));
        palyerImage2.setImage(new Image(SanGuoShaApplication.class.getResource("images/赵云.png").toString()));
        palyerImage3.setImage(new Image(SanGuoShaApplication.class.getResource("images/关羽.png").toString()));

        // 确保 rootPane 可以接收键盘事件
        rootPane.setFocusTraversable(true);

        // 添加键盘事件监听器
        root.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.A) {
                // 触发 addCard 方法
                Game.getCard(Game.getPlayerArr()[1], Game.getPlayerArr()[1].getPlayerCard(), 1);
                addCard(Game.getPlayerArr()[1].getPlayerCard().get(Game.getPlayerArr()[1].getPlayerCard().size() - 1)); // 调用 addCard 方法
            }
            else if(event.getCode()==KeyCode.D)
            {
                Player player = Game.getPlayerArr()[1];
                int newHp = player.getNowHp() - 1;
                player.setNowHp(newHp);
                System.out.println("New HP: " + newHp); // 打印新的 HP 值
            }
        });

        // 请求焦点
        rootPane.requestFocus();
        currentPhaseID = 1;
        operatePhase(1);
    }
    public void botDoCard(Card card)
    {
        String path = card.getPath();
        System.out.println(path);
        // 临时创建一个图像
        ImageView imageView = new ImageView(new Image(SanGuoShaApplication.class.getResource(path).toString()));
        imageView.setPreserveRatio(true);
        imageView.setFitHeight(180);

    }

    /**
     * 玩家确认手牌的使用对象后发生的方法
     * @param mouseEvent
     */
    public void vertifyTarget(MouseEvent mouseEvent) {
        System.out.println("vertify:" + selectedCard.getName());
        if(selected) {
            ImageView imageView = nowImage;
            ImageView move = new ImageView(imageView.getImage());
            move.setFitHeight(180);
            move.setPreserveRatio(true);

            // 获取初始位置
            Bounds moveBounds = imageView.localToScene(imageView.getBoundsInLocal());
            move.setLayoutX(moveBounds.getMinX());
            move.setLayoutY(moveBounds.getMinY());

            // 将 move 添加到 rootPane
            rootPane.getChildren().add(move);

            // 获取 showCardImage 在场景中的位置
            Bounds showCardBounds = showCardImage.localToScene(showCardImage.getBoundsInLocal());

            // 创建平移动画
            TranslateTransition translateTransition = new TranslateTransition(Duration.seconds(1), move);

            // 设置初始位置
            translateTransition.setFromX(move.getTranslateX());
            translateTransition.setFromY(move.getTranslateY());

            // 设置目标位置为固定位置 (X = 554.41552734375, Y = 77.0)
            translateTransition.setToX(574.41552734375 - move.getLayoutX());
            translateTransition.setToY(77.0 - move.getLayoutY());

            // 动画结束后可以选择移除卡牌
            playerCard1.getChildren().remove(nowImage);

            // 播放动画
            translateTransition.play();

            // 动画结束后打印卡牌移动后的位置信息
            translateTransition.setOnFinished(e -> {
                // 打印卡牌的 TranslateX 和 TranslateY
//                System.out.println("移动结束，卡牌最终位置:");
//                System.out.println("TranslateX: " + move.getTranslateX());
//                System.out.println("TranslateY: " + move.getTranslateY());
                if(isDoPhase)
                {
//                    if(selectedCard.getName().equals("杀"))
//                    {
//                        inShaPhase = true;
//                        while(inShaPhase) {
//                            choice2.setVisible(true);
//                            choice3.setVisible(true);
//                            vertify.setDisable(true);
//                            vertify.setOpacity(0.6);
//                            cancel.setDisable(true);
//                        }
//
//                        vertify.setDisable(false);
//                        vertify.setOpacity(1);
//
//                        target = null;
//                    }
                }
            });
            Game.getPlayerArr()[1].getPlayerCard().remove(selectedCard);
            System.out.println(Game.getPlayerArr()[1].getPlayerCard().size());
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

    public void endPhase(MouseEvent mouseEvent) {
        if(inPhase)
        {
            inPhase = false;
            vertify.setOpacity(0.6);
            cancel.setOpacity(0.6);
        }
        currentPhaseID++;
        operatePhase(currentPhaseID);
    }
    public void bot2()
    {
        bot3();
    }
    public void bot3()
    {
        currentPhaseID=1;
        operatePhase(currentPhaseID);
    }
    public void operatePhase(int ID)
    {
        PauseTransition pause = new PauseTransition(Duration.seconds(1)); // 创建一个 1 秒的延时
        switch (ID%4)
        {
            case 1:
                tipLabel.setText("摸牌阶段，玩家摸牌");
                ArrayList<Card> cards = new ArrayList<>();
                Game.getCard(Game.getPlayerArr()[1],Game.getPlayerArr()[1].getPlayerCard(),2);
                cards = Game.getPlayerArr()[1].getPlayerCard();
                addCard(cards.get(cards.size()-1));
                addCard(cards.get(cards.size()-2));
                operatePhase(++currentPhaseID);
                pause.play();
                break;
            case 2:
                tipLabel.setText("出牌阶段，请选择一张牌");
                inPhase = true ;
                isDoPhase = true;
                cancel.setOpacity(1);
                pause.play();
                break;
            case 3:
                isDoPhase = false;
                tipLabel.setText("弃牌阶段，请弃牌到牌数少于血量");
                pause.play();
                break;
            case 0:
                tipLabel.setText("回合外");
                bot2();
                pause.play();
                break;
        }
    }

    public void choosePlayer3(MouseEvent mouseEvent) {
        target = Game.getPlayerArr()[3];
        inShaPhase = false;
    }

    public void choosePlayer2(MouseEvent mouseEvent) {
        target = Game.getPlayerArr()[2];
        inShaPhase = false;
    }
}
