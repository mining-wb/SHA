//package com.JavaBean.RealCard;
//
//import com.JavaBean.Card;
//import com.logic.Sanguosha.Player;
//
//public class Taoyuan extends Card {
//    static String cardIntroduce = "全体玩家恢复1滴体力值";
//    public Taoyuan() {
//        super("桃园结义");
//    }
//
//    public void use(Player user) {
//        System.out.println(user.getName() + " 使用了【" + getName());
//        //所有人都生命+1
//        for(Player thePlayer : PlayerList) {
//            if(thePlayer.getActualHP() != thePlayer.getMaximumHP()){
//                thePlayer.recoverHP();
//                thePlayer.getHP().rePaintHP();
//            }
//        }
//    }
//}
