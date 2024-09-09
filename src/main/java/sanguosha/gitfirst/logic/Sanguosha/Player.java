package sanguosha.gitfirst.logic.Sanguosha;


import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.JavaBean.Charactor.Character;
import sanguosha.gitfirst.SanGuoShaApplication;
import sanguosha.gitfirst.logic.Phases.Phases;

import java.util.ArrayList;

public class Player {
    public boolean isCanAdd() {
        return canAdd;
    }

    public boolean isCanDo() {
        return canDo;
    }

    public int getCurrentID() {
        return currentID;
    }

    public void setCurrentID(int currentID) {
        this.currentID = currentID;
    }

    public int getOperationID() {
        return operationID;
    }

    public String getName() {
        return name;
    }

    public boolean isDead() {
        return dead;
    }

    private int killNum;//出杀次数
    private boolean dead;
    private String name;
    private VBox cardsView;
    private int operationID;
    private int currentID;//当前阶段id
    private boolean canAdd;
    private boolean canDo;
    private int id; // 自己的id
    private int nextId; // 下一位玩家id
    private int maxHp; // 血量上限
    private IntegerProperty nowHp = new SimpleIntegerProperty(this, "nowHp", 4); // 将当前血量变为 IntegerProperty
    private Phases phases;
    private ArrayList<Card> playerCard = new ArrayList<>(); // 手牌
    int identity; // 身份
    private Card weaponsslot; // 武器栏
    private  Card column; // 防具栏
    private Card minushorse; // 减一马
    private Card pushhorse; // 加一马
    private Character character; // 武将
    boolean isalive;


    public Player() {
    }

    public Player(int identity, Character character) {
        this.identity = identity;
        this.character = character;
        this.killNum = 1;
        if (this.identity == 1) {
            id = 1;
            maxHp = 1 + character.getHp();
        } else if (this.identity == 2) {
            id = 2;
            maxHp = character.getHp();
        } else {
            id = 3;
            maxHp = character.getHp();
        }
        nextId = id + 1;
        nowHp.set(maxHp); // 初始化当前血量为最大血量
    }


    public Player(int id, int nextId, int maxHp, IntegerProperty nowHp, ArrayList<Card> playerCard, int identity, Card weaponsslot, Card column, Card minushorse, Card pushhorse, Character character, boolean isalive) {
        this.id = id;
        this.nextId = nextId;
        this.maxHp = maxHp;
        this.nowHp = nowHp;
        this.playerCard = playerCard;
        this.identity = identity;
        this.weaponsslot = weaponsslot;
        this.column = column;
        this.minushorse = minushorse;
        this.pushhorse = pushhorse;
        this.character = character;
        this.isalive = isalive;
    }

    /**
     * 获取
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 获取
     * @return nextId
     */
    public int getNextId() {
        return nextId;
    }

    /**
     * 设置
     * @param nextId
     */
    public void setNextId(int nextId) {
        this.nextId = nextId;
    }

    /**
     * 获取
     * @return maxHp
     */
    public int getMaxHp() {
        return maxHp;
    }

    /**
     * 设置
     * @param maxHp
     */
    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }
    /**
     * 获取当前血量
     */
    public int getNowHp() {
        return nowHp.get();
    }

    /**
     * 设置当前血量
     */
    public void setNowHp(int nowHp) {
        this.nowHp.set(nowHp);
        if (nowHp <= 0) {
            dead = true;  // 设置为死亡状态
            System.out.println(name + " is dead."); // 输出死亡信息
        }
    }

    /**
     * 获取当前血量的属性
     */
    public IntegerProperty nowHpProperty() {
        return nowHp;
    }

    /**
     * 获取
     * @return playerCard
     */
    public ArrayList<Card> getPlayerCard() {
        return playerCard;
    }

    /**
     * 设置
     * @param playerCard
     */
    public void setPlayerCard(ArrayList<Card> playerCard) {
        this.playerCard = playerCard;
    }

    /**
     * 获取
     * @return identity
     */
    public int getIdentity() {
        return identity;
    }

    /**
     * 设置
     * @param identity
     */
    public void setIdentity(int identity) {
        this.identity = identity;
    }

    /**
     * 获取
     * @return weaponsslot
     */
    public Card getWeaponsslot() {
        return weaponsslot;
    }

    /**
     * 设置
     * @param weaponsslot
     */
    public void setWeaponsslot(Card weaponsslot) {
        this.weaponsslot = weaponsslot;
    }

    /**
     * 获取
     * @return column
     */
    public Card getColumn() {
        return column;
    }

    /**
     * 设置
     * @param column
     */
    public void setColumn(Card column) {
        this.column = column;
    }

    /**
     * 获取
     * @return minushorse
     */
    public Card getMinushorse() {
        return minushorse;
    }

    /**
     * 设置
     * @param minushorse
     */
    public void setMinushorse(Card minushorse) {
        this.minushorse = minushorse;
    }

    /**
     * 获取
     * @return pushhorse
     */
    public Card getPushhorse() {
        return pushhorse;
    }

    /**
     * 设置
     * @param pushhorse
     */
    public void setPushhorse(Card pushhorse) {
        this.pushhorse = pushhorse;
    }

    /**
     * 获取
     * @return character
     */
    public Character getCharacter() {
        return character;
    }

    /**
     * 设置
     * @param character
     */
    public void setCharacter(Character character) {
        this.character = character;
    }

    /**
     * 获取
     * @return isalive
     */
    public boolean isIsalive() {
        return isalive;
    }

    /**
     * 设置
     * @param isalive
     */
    public void setIsalive(boolean isalive) {
        this.isalive = isalive;
    }

    public String toString() {
        return "Player{id = " + id + ", nextId = " + nextId + ", maxHp = " + maxHp + ", nowHp = " + nowHp + ", playerCard = " + playerCard + ", identity = " + identity + ", weaponsslot = " + weaponsslot + ", column = " + column + ", minushorse = " + minushorse + ", pushhorse = " + pushhorse + ", character = " + character + ", isalive = " + isalive + "}";
    }


    public void recoverHP() {
    }

    public void drawCards(int i) {
    }

    public VBox getCardsView() {
        return cardsView;
    }

    public void setCardsView(VBox cardsView) {
        this.cardsView = cardsView;
    }
    public ImageView[] showCards()
    {
        ImageView[] imageViews = new ImageView[this.playerCard.size()];
        for (int i = 0; i < playerCard.size(); i++) {
            imageViews[i] = playerCard.get(i).getView();
        }
        return imageViews;
    }

    public int getKillNum() {
        return killNum;
    }

    public void setKillNum(int killNum) {
        this.killNum = killNum;
    }

    public Phases getPhases() {
        return phases;
    }
    public Player getPlayer() {
        return Player.this;
    }
}

