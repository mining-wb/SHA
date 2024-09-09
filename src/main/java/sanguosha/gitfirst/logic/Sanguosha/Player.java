package sanguosha.gitfirst.logic.Sanguosha;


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
    private int nowHp; // 当前血量与手牌上限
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
        if(this.identity == 1)
        {
            id = 1;
            maxHp = 1 + character.getHp();
        }
        else if(this.identity == 2){
            id = 2;
            maxHp = character.getHp();
        }
        else
        {
            id = 3;
            maxHp = character.getHp();
        }
        nextId = id + 1;
    }

    public Player(int id, int nextId, int maxHp, int nowHp, ArrayList<Card> playerCard, int identity, Card weaponsslot, Card column, Card minushorse, Card pushhorse, Character character, boolean isalive) {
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
     * 获取
     * @return nowHp
     */
    public int getNowHp() {
        return nowHp;
    }

    /**
     * 设置
     * @param nowHp
     */
    public void setNowHp(int nowHp) {
        this.nowHp = nowHp;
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

