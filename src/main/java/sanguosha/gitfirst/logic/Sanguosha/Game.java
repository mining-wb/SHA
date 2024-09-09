package sanguosha.gitfirst.logic.Sanguosha;

import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.JavaBean.Charactor.*;
import sanguosha.gitfirst.JavaBean.Charactor.Character;
import sanguosha.gitfirst.logic.Phases.Phases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Game {
    static int[] identityArr = new int[]{1, 2, 3}; // 身份数组
    static ArrayList<Character> characterList = new ArrayList<>(); // 武将列表
    static ArrayList<Card> discard = new ArrayList<>(); // 弃牌堆
    static ArrayList<Card> cardList = new ArrayList<>(); // 牌堆

    static Player[] PlayerArr = new Player[4]; // 存放玩家

    public static Player[] getPlayerArr() {
        return PlayerArr;
    }

    static {
        // 随机分配身份
        Random r = new Random();
        for (int i = 0; i < identityArr.length; i++) {
            int index = r.nextInt(3);
            int temp = identityArr[index];
            identityArr[index] = identityArr[i];
            identityArr[i] = temp;
        }

        // 分配身份和武将
        Collections.addAll(characterList, new HuangGai(), new ZhangFei());

        ArrayList<Character> rememberList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            while (true) {
                Character character = getCharacter(characterList);
                if (check_IF_Exist(rememberList, character)) {
                    continue;
                } else {
                    PlayerArr[i + 1] = new Player(identityArr[i], character); // 从1开始存放
                    character.setPlayer(PlayerArr[i + 1]);
                    rememberList.add(character);
                    break;
                }
            }
        }

        // 初始化牌堆
        initializeCardList();

        // 每名玩家抽4张牌作为初始手牌
        getCard(PlayerArr[1], PlayerArr[1].getPlayerCard(), 4);
        getCard(PlayerArr[2], PlayerArr[2].getPlayerCard(), 4);
        getCard(PlayerArr[3], PlayerArr[3].getPlayerCard(), 4);

        shuffleCardList();
    }

    // 开始游戏
    public void startGame() {
        Phases phases = new Phases(); // 创建阶段

        while (true) {
            for (int i = 1; i <= 3; i++) { // 依次执行每个玩家的回合
                Player currentPlayer = PlayerArr[i];
                System.out.println(currentPlayer.getName() + " 的回合开始：");
                phases.StartPhases(currentPlayer); // 执行玩家的所有阶段
            }
            int cnt=0;
            for (Player player : PlayerArr) {
                if(player.isalive)cnt++;
            }
            if(cnt<=1)break;
        }
    }

    // 判断游戏是否结束
    private boolean isGameOver() {
        // 实现游戏结束的逻辑，这里暂时返回 false 表示游戏永不结束
        return false;
    }

    // 初始化牌堆
    public static void initializeCardList() {
        cardList.add(new Card("万箭齐发", true, "A", "Heart"));
        cardList.add(new Card("仁王盾", false, "2", "Club"));
        cardList.add(new Card("八卦阵", true, "2", "Club"));
        cardList.add(new Card("八卦阵", true, "2", "Spade"));
        cardList.add(new Card("南蛮入侵", true, "7", "Club"));
        cardList.add(new Card("南蛮入侵", true, "K", "Spade"));
        cardList.add(new Card("南蛮入侵", true, "7", "Spade"));
        cardList.add(new Card("大宛", false, "K", "Spade"));
        cardList.add(new Card("寒冰剑", false, "2", "Spade"));
        for (int i = 7; i <= 10; i ++) {
            if(i == 10){
                cardList.add(new Card("无中生有", true, "J", "Heart"));
            }
            cardList.add(new Card("无中生有", true, Integer.toString(i), "Heart"));
        }

        // 杀 Club 2 - 10 + J
        for (int i = 2; i <= 11; i ++) {
            if(i == 11){
                cardList.add(new Card("杀", true, "J", "Club"));
            }
            cardList.add(new Card("杀", true, Integer.toString(i), "Club"));
        }

        // 杀 Spade 4 - 10
        for (int i = 4; i <= 10; i++) {
            cardList.add(new Card("杀", true, Integer.toString(i), "Spade"));
        }

        // 杀 Diamond 4 - 10 + K
        for (int i = 4; i <= 11; i++) {
            if(i == 11){
                cardList.add(new Card("杀", true, "K", "Diamond"));
            }
            cardList.add(new Card("杀", true, Integer.toString(i), "Diamond"));
        }

        // 杀 Heart J 4 7 10
        for(int i = 1; i <= 10; i += 3){
            if(i == 1){
                cardList.add(new Card("杀", true, "J", "Heart"));
            }
            cardList.add(new Card("杀", true, Integer.toString(i), "Heart"));
        }

        // 桃 Diamond Q 2 3
        for (int i = 1; i <= 3; i++) {
            if(i == 1){
                cardList.add(new Card("桃", true, "Q", "Diamond"));
            }
            cardList.add(new Card("桃", true, Integer.toString(i), "Diamond"));
        }

        // 桃 Heart 3 - 9 Q
        for (int i = 3; i <= 10; i++) {
            if(i == 10){
                cardList.add(new Card("桃", true, "Q", "Heart"));
            }
            cardList.add(new Card("桃", true, Integer.toString(i), "Heart"));
        }

        cardList.add(new Card("桃园结义", true, "A", "Heart"));
        cardList.add(new Card("爪黄飞电", true, "1", "Heart"));
        cardList.add(new Card("的卢", true, "5", "Club"));
        cardList.add(new Card("紫骍", true, "2", "Diamond"));
        cardList.add(new Card("绝影", true, "5", "Spade"));
        cardList.add(new Card("诸葛连弩", true, "A", "Diamond"));
        cardList.add(new Card("诸葛连弩", true, "A", "Club"));
        cardList.add(new Card("赤兔", true, "5", "Heart"));

        for (int i = 1; i <= 10; i++) {
            if(i == 1){
                cardList.add(new Card("闪", false, "J", "Diamond"));
            }
            cardList.add(new Card("闪", false, Integer.toString(i), "Diamond"));
        }

        cardList.add(new Card("闪", false, "J", "Heart"));
        cardList.add(new Card("闪", false, "K", "Heart"));
        cardList.add(new Card("闪", false, "Q", "Heart"));
        cardList.add(new Card("闪", false, "2", "Heart"));
        cardList.add(new Card("闪", false, "8", "Heart"));
        cardList.add(new Card("闪", false, "9", "Heart"));
        cardList.add(new Card("青釭剑", true, "6", "Spade"));
        cardList.add(new Card("青龙偃月刀", true, "5", "Spade"));
        cardList.add(new Card("骅骝", true, "K", "Diamond"));

        shuffleCardList();

        // 省略其他牌的添加...
    }

    // 洗牌
    public static void shuffleCardList() {
        Collections.shuffle(cardList);
    }

    // 抽牌功能
    public static void getCard(Player player, ArrayList<Card> playerCards, int numCards) {
        for (int i = 0; i < numCards; i++) {
            if (cardList.isEmpty()) {
                if (discard.isEmpty()) {
                    System.out.println("牌堆和弃牌堆都没卡牌了");
                    return;
                } else {
                    cardList.addAll(discard);
                    discard.clear();
                    shuffleCardList();
                }
            }
            playerCards.add(cardList.remove(0));
        }
    }

    // 随机分配武将
    public static Character getCharacter(ArrayList<Character> characterList) {
        Random r = new Random();
        return characterList.get(r.nextInt(characterList.size()));
    }

    // 判断武将是否已被分配
    public static boolean check_IF_Exist(ArrayList<Character> rememberList, Character character) {
        return rememberList.contains(character);
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.startGame(); // 启动游戏
    }
}
