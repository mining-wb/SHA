package sanguosha.gitfirst.logic.Sanguosha;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import sanguosha.gitfirst.GameView;
import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.JavaBean.CardColor;
import sanguosha.gitfirst.JavaBean.Charactor.*;
import sanguosha.gitfirst.JavaBean.Charactor.Character;
import sanguosha.gitfirst.JavaBean.RealCard.Nanman;
import sanguosha.gitfirst.JavaBean.RealCard.Sha;
import sanguosha.gitfirst.JavaBean.RealCard.Wanjian;
import sanguosha.gitfirst.SanGuoShaApplication;
import sanguosha.gitfirst.logic.Phases.AddCardPhase;
import sanguosha.gitfirst.logic.Phases.EndPhase;
import sanguosha.gitfirst.logic.Phases.Phases;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Random;

public class Game {
    /*
     * 实现三国杀游戏内部逻辑:
     * 1.身份随机分配
     * 2.武将随机分配
     * 3.牌堆
     * 4.创建三个player对象
     */

    // 静态代码块
    // 特点: 随着类的加载而加载的, 而且只执行一次
    // 变量申明区

    /*
     * identityList -> 记录身份
     *      1 -> 主公
     *      2 -> 反贼1
     *      2 -> 反贼2
     * cardList -> 记录卡堆
     * characterList -> 记录武将
     * discard -> 记录弃牌
     * playerCard1-3 -> 玩家1-3的手牌
     * player1-3 -> 玩家1-3
     */
    static int[] identityArr = new int[]{1, 2, 3};
    static ArrayList<Character> characterList = new ArrayList<>();
    static ArrayList<Card> discard = new ArrayList<>();

    public static ArrayList<Card> getCardList() {
        return cardList;
    }

    public static void setCardList(ArrayList<Card> cardList) {
        Game.cardList = cardList;
    }

    static ArrayList<Card> cardList = new ArrayList<>();

//    static ArrayList<Card> playerCard1 = new ArrayList<>();
//    static ArrayList<Card> playerCard2 = new ArrayList<>();
//    static ArrayList<Card> playerCard3 = new ArrayList<>();


    public static Player[] getPlayerArr() {
        return PlayerArr;
    }

    // 1.创建一个player数组, 存放四个player对象
    // 从下标为1开始使用
    /*static Player player1 = new Player();
    static Player player2 = new Player();
    static Player player3 = new Player();*/
    static Player[] PlayerArr = new Player[]{new Player(),new Player(),new Player(),new Player()};

    // 静态区代码
    static {

        // 创建随机对象
        Random r = new Random();

        // 2.身份随机分配
        /**
         * 一个主公, 两个反贼
         */

//        // 打乱身份数组identity
//        for (int i = 0; i < identityArr.length; i++) {
//            int index = r.nextInt(3);
//            int temp = identityArr[index];
//            identityArr[index] = identityArr[i];
//            identityArr[i] = temp;
//        }
//
//        // 分配身份
//        PlayerArr[1] = new Player();
//        PlayerArr[2] = new Player();
//        PlayerArr[3] = new Player();
//        PlayerArr[1].setIdentity(identityArr[0]);
//        PlayerArr[2].setIdentity(identityArr[1]);
//        PlayerArr[3].setIdentity(identityArr[2]);
//
//
//        // 3.武将随机分配
//        // Collections.addAll(characterList, new caocao()......);
//        Collections.addAll(characterList, new HuangGai(), new ZhangFei()) ;
//        // System.out.println(characterList.size());
//
//        // rememberList -> 记录已经被分配的武将
//        ArrayList<Character> rememberList = new ArrayList<>();
//        for (int i = 0; i < 3; i++) {
//            while (true) {
//                Character character = getCharacter(characterList);
//                if(check_IF_Exist(rememberList, character)){
//                    // 该武将已经被分配 -> 重新分配
//                    continue;
//                }else{
//                    // 该武将未被分配 -> 分配给该玩家并将玩家对象传入其武将类 -> 记录该被分配武将
//                    if(i == 0) {
//                        PlayerArr[1].setCharacter(character);
//                        character.setPlayer(PlayerArr[1]);
//                    } else if (i == 1){
//                        PlayerArr[2].setCharacter(character);
//                        character.setPlayer(PlayerArr[2]);
//                    } else if (i == 2){
//                        PlayerArr[3].setCharacter(character);
//                        character.setPlayer(PlayerArr[3]);
//                    }
//                    rememberList.add(character);
//                    break;
//                }
//            }
//        }
        // 4.牌堆
        /*
            1个洗牌堆, 1个弃牌堆
            逻辑: 每次游戏开局的牌进行打乱, 然后每回合玩家的弃牌放入弃牌堆中, 当牌堆的长度为0时, 把弃牌堆的牌放入洗牌堆中, 并对洗牌堆进行随机打乱
         */

        // 初始化牌堆
        initializeCardList();
        // 玩家开始抽牌
        getCard(PlayerArr[1], PlayerArr[1].getPlayerCard(), 4);
        getCard(PlayerArr[2], PlayerArr[2].getPlayerCard(), 4);
        getCard(PlayerArr[3], PlayerArr[3].getPlayerCard(), 4);
        shuffleCardList();


    }

    /*
     * cardList -> 记录卡堆
     * discard -> 记录弃牌
     */

    // 初始化牌堆
    // cardList.add();
    public static void initializeCardList() {
        cardList.add(new Card("万箭齐发", true, 1, "Heart"));
        cardList.add(new Card("仁王盾", false, 2, "Club"));
        cardList.add(new Card("八卦阵", true, 2, "Club"));
        cardList.add(new Card("八卦阵", true, 2, "Spade"));
        cardList.add(new Card("南蛮入侵", true, 7, "Club"));
        cardList.add(new Card("南蛮入侵", true, 13, "Spade"));
        cardList.add(new Card("南蛮入侵", true, 7, "Spade"));
        cardList.add(new Card("大宛", false, 13, "Spade"));
        cardList.add(new Card("寒冰剑", false, 2, "Spade"));
        for (int i = 7; i <= 10; i ++) {
            if(i == 10){
                cardList.add(new Card("无中生有", true, 11, "Heart"));
                continue;
            }
            cardList.add(new Card("无中生有", true, i, "Heart"));
        }

        // 杀 Club 2 - 10 + J
        for (int i = 2; i <= 11; i ++) {
            if(i == 11){
                cardList.add(new Card("杀", true, 11, "Club"));
                continue;
            }
            cardList.add(new Card("杀", true, i, "Club"));
        }

        // 杀 Spade 4 - 10
        for (int i = 4; i <= 10; i++) {
            cardList.add(new Card("杀", true, i, "Spade"));
        }

        // 杀 Diamond 4 - 10 + K
        for (int i = 4; i <= 11; i++) {
            if (i == 11) {
                cardList.add(new Card("杀", true, 13, "Diamond"));
            } else {
                cardList.add(new Card("杀", true, i, "Diamond"));
            }
        }

        // 杀 Heart J 4 7 10
        for(int i = 1; i <= 10; i += 3){
            if(i == 1){
                cardList.add(new Card("杀", true, 11, "Heart"));
                continue;
            }
            else
            {
                cardList.add(new Card("杀", true, i, "Heart"));
            }
        }

        // 桃 Diamond Q 2 3
        for (int i = 1; i <= 3; i++) {
            if(i == 1){
                cardList.add(new Card("桃", true, 12, "Diamond"));
                continue;
            }
            else
            {
                cardList.add(new Card("桃", true, i, "Diamond"));

            }
        }

        // 桃 Heart 3 - 9 Q
        for (int i = 3; i <= 10; i++) {
            if(i == 10){
                cardList.add(new Card("桃", true, 12, "Heart"));
                continue;
            }
            cardList.add(new Card("桃", true, i, "Heart"));
        }

        cardList.add(new Card("桃园结义", true, 1, "Heart"));
        cardList.add(new Card("爪黄飞电", true, 1, "Heart"));
        cardList.add(new Card("的卢", true, 5, "Club"));
        cardList.add(new Card("紫骍", true, 2, "Diamond"));
        cardList.add(new Card("绝影", true, 5, "Spade"));
        cardList.add(new Card("诸葛连弩", true, 1, "Diamond"));
        cardList.add(new Card("诸葛连弩", true, 1, "Club"));
        cardList.add(new Card("赤兔", true, 5, "Heart"));

        for (int i = 1; i <= 10; i++) {
            if(i == 1){
                cardList.add(new Card("闪", false, 11, "Diamond"));
                continue;
            }
            cardList.add(new Card("闪", false, i, "Diamond"));
        }

        cardList.add(new Card("闪", false, 11, "Heart"));
        cardList.add(new Card("闪", false, 13, "Heart"));
        cardList.add(new Card("闪", false, 12, "Heart"));
        cardList.add(new Card("闪", false, 2, "Heart"));
        cardList.add(new Card("闪", false, 8, "Heart"));
        cardList.add(new Card("闪", false, 9, "Heart"));
        cardList.add(new Card("青釭剑", true, 6, "Spade"));
        cardList.add(new Card("青龙偃月刀", true, 5, "Spade"));
        cardList.add(new Card("骅骝", true, 13, "Diamond"));

        shuffleCardList();
    }

    // 洗牌功能
    public static void shuffleCardList() {
        Collections.shuffle(cardList);
    }

    // 玩家抽牌功能，玩家从洗牌堆抽取指定数量的牌
    public static void getCard(Player player, ArrayList<Card> playerCards, int numCards) {
        for (int i = 0; i < numCards; i++) {
            if (cardList.isEmpty()) {
                // 牌堆空
                if (discard.isEmpty()) {
                    // 弃牌堆空
                    System.out.println("牌堆和弃牌堆都没卡牌了");
                    return;
                } else {
                    // 牌堆空, 但弃牌堆非空时 -> 将弃牌堆的牌洗回牌堆并打乱
                    cardList.addAll(discard);
                    // 将弃牌堆放入牌堆后, 把弃牌堆清空
                    discard.clear();
                    shuffleCardList();
                }
            }
            // 抽取一张牌
            playerCards.add(cardList.remove(0));
        }
    }

    // 摸牌作为判定功能, 从卡牌堆抽取一张卡牌, 用来判断
    public static String Decision(ArrayList<String> list){
        // 只可能为牌堆为空, 不存在弃牌堆为空的情况
        if(list.isEmpty()){
            // 牌堆空, 但弃牌堆非空时 -> 将弃牌堆的牌洗回牌堆并打乱
            cardList.addAll(discard);
            // 将弃牌堆放入牌堆后, 把弃牌堆清空
            discard.clear();
            shuffleCardList();
        } else {
            return list.remove(0);
        }
        return null;
    }

    // 玩家弃牌，将卡牌加入弃牌堆
    public static void discardCard(Player player, Card card, ArrayList<Card> playerCards, boolean flag) {
        // 两种情况: 1.被顺手牵羊或过河拆桥导致丢牌
        //          2. 回合结束主动弃牌
        if (playerCards.contains(card)) {
            playerCards.remove(card);
            discard.add(card);
        }

        // 如果flag为true则主动弃牌, 如果flag为false则被动弃牌
        if(flag){

        }
    }

    /**
     * func: 随机分配一个武将
     * @param characterList
     * @return
     */
    public static Character getCharacter(ArrayList<Character> characterList){
        Random r = new Random();
        int index = r.nextInt(characterList.size());
        Character character = characterList.get(index);
        return character;
    }

    /**
     * func: 判断随机生成的武将是否已经分配
     *       如果已经分配返回true
     *       否则返回false
     * @param rememberList
     * @param character
     * @return
     */
    public static boolean check_IF_Exist(ArrayList<Character> rememberList, Character character) {
        for (int i = 0; i < rememberList.size(); i++) {
            if (character.equals(rememberList.get(i))) {
                return true;
            }
        }
        return false;
    }
    public static void getStart()
    {
        int turn =1;
        while(PlayerArr[2].isalive||PlayerArr[3].isalive){
            if(turn%3==1){
                Phases phases = new Phases();
                phases.StartPhases(PlayerArr[1]);
            }else{
                Player player = PlayerArr[turn%3];
                ArrayList<Card> cards = player.getPlayerCard();

                //人机摸牌
                AddCardPhase addCardPhase = new AddCardPhase();
                addCardPhase.PhaseStart(player);

                //人机出牌
                for(int i=0;i<cards.size();i++){
                    if(Objects.equals(cards.get(i).getName(), "杀")){
                        Sha sha = new Sha();
                        sha.use(player,PlayerArr[1]);
                    }
                    if(Objects.equals(cards.get(i).getName(), "万箭齐发")){
                        Wanjian wanjian = new Wanjian();
                        wanjian.use(player);
                    }
                    if(Objects.equals(cards.get(i).getName(), "南蛮入侵")){
                        Nanman nanman = new Nanman();
                        nanman.use(player);
                    }
                }

                //人机弃牌阶段
                for(int i=0;i<(player.getMaxHp()-player.getNowHp());i++){
                    if(!cards.isEmpty()) //还有手牌
                        cards.remove(cards.get(cards.size()-1));//每次弃末尾一张手牌
                }

                //人机结束阶段
                EndPhase endPhase = new EndPhase();
                endPhase.PhaseStart(player);
            }
            turn++;
        }
    }
}

