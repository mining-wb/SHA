package sanguosha.gitfirst.logic.Sanguosha;

import java.util.ArrayList;
import java.util.Collections;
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
    private Player nowPlayer;
    static int[] identityArr = new int[]{1, 2, 3};
    // static ArrayList<Character> characterList = new ArrayList<>();
    static ArrayList<String> characterList = new ArrayList<>();
    // static ArrayList<Card> discard = new ArrayList<>();
    // static ArrayList<Card> cardList = new ArrayList<>();
    static ArrayList<String> discard = new ArrayList<>();
    static ArrayList<String> cardList = new ArrayList<>();
    // static ArrayList<Card> playerCard1 = new ArrayList<>();
    // static ArrayList<Card> playerCard2 = new ArrayList<>();
    // static ArrayList<Card> playerCard3 = new ArrayList<>();
    static ArrayList<String> playerCard1 = new ArrayList<>();
    static ArrayList<String> playerCard2 = new ArrayList<>();
    static ArrayList<String> playerCard3 = new ArrayList<>();

    public static Player[] getPlayerArr() {
        return PlayerArr;
    }

    // 1.创建三个player对象
    /*static Player player1 = new Player();
    static Player player2 = new Player();
    static Player player3 = new Player();*/
    static Player[] PlayerArr = new Player[4];

    // 静态区代码
    static {
        // 创建随机对象
        Random r = new Random();

        // 2.身份随机分配
        /**
         * 一个主公, 两个反贼
         */

        // 打乱身份数组identity
        for (int i = 0; i < identityArr.length; i++) {
            int index = r.nextInt(3);
            int temp = identityArr[index];
            identityArr[index] = identityArr[i];
            identityArr[i] = temp;
        }

        // 分配身份
        PlayerArr[1].setIdentity(identityArr[0]);
        PlayerArr[2].setIdentity(identityArr[1]);
        PlayerArr[3].setIdentity(identityArr[2]);


        // 3.武将随机分配
        // Collections.addAll(characterList, new caocao()......);
        Collections.addAll(characterList, "曹操", "刘备", "张飞", "吕蒙", "司马懿", "黄盖");
        // System.out.println(characterList.size());

        // rememberList -> 记录已经被分配的武将
        ArrayList<String> rememberList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            while (true) {
                String Character = getCharacter(characterList);
                if(check_IF_Exist(rememberList, Character)){
                    // 该武将已经被分配 -> 重新分配
                    continue;
                }else{
                       // 该武将未被分配 -> 分配给该玩家 -> 记录该被分配武将
                    if(i == 0) {
                        // PlayerArr[1].setCharacter(Character);
                    } else if (i == 1){
                        // PlayerArr[2].setCharacter(Character);
                    } else if (i == 2){
                        // PlayerArr[3].setCharacter(Character);
                    }
                    rememberList.add(Character);
                    break;
                }
            }
        }

        // 4.牌堆
        /*
            1个洗牌堆, 1个弃牌堆
            逻辑: 每次游戏开局的牌进行打乱, 然后每回合玩家的弃牌放入弃牌堆中, 当牌堆的长度为0时, 把弃牌堆的牌放入洗牌堆中, 并对洗牌堆进行随机打乱
         */

        // 初始化牌堆
        initializeCardList();

        // 玩家开始抽牌
        getCard(PlayerArr[1], playerCard1, 4);
        getCard(PlayerArr[2], playerCard2, 4);
        getCard(PlayerArr[3], playerCard3, 4);

        shuffleCardList();
    }

    /*
     * cardList -> 记录卡堆
     * discard -> 记录弃牌
     */

    // 初始化牌堆
    // 把杀闪桃换成数据库中的即可
    public static void initializeCardList() {
        for (int i = 0; i < 10; i++) {
            cardList.add("杀");
            cardList.add("闪");
            cardList.add("桃");
        }
        shuffleCardList();
    }

    // 洗牌功能
    public static void shuffleCardList() {
        Collections.shuffle(cardList);
    }

    // 玩家抽牌功能，玩家从洗牌堆抽取指定数量的牌
    public static void getCard(Player player, ArrayList<String> playerCards, int numCards) {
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
    public static void discardCard(Player player, String card, ArrayList<String> playerCards, boolean flag) {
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
    public static String getCharacter(ArrayList<String> characterList){
        Random r = new Random();
        int index = r.nextInt(characterList.size());
        String Character = characterList.get(index);
        return Character;
    }

    /**
     * func: 判断随机生成的武将是否已经分配
     *       如果已经分配返回true
     *       否则返回false
     * @param rememberList
     * @param character
     * @return
     */
    public static boolean check_IF_Exist(ArrayList<String> rememberList, String character){
        for (int i = 0; i < rememberList.size(); i++) {
            if(character.equals(rememberList.get(i))){
                return true;
            }
        }
        return false;
    }

    public Player getNowPlayer() {
        return nowPlayer;
    }

    public void setNowPlayer(Player nowPlayer) {
        this.nowPlayer = nowPlayer;
    }
}

