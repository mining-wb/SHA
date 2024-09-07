//package com.JavaBean.RealCard;
//
//import com.JavaBean.Card;
//import com.logic.Sanguosha.Player;
//
//public class Wanjian extends Card {
//    static String cardIntroduce = "除你以外的其他玩家需依次打出一张【闪】，否则受到一点伤害";
//    public Wanjian() {
//        super("万箭齐发");
//    }
//    public void use(Player user){
//        System.out.println(user.getName() + " 使用了【" + getName());
//
//        for(Player thePlayer : PlayerList) {
//            if(thePlayer.getID()!=user.getID){//除本人外
//                if (thePlayer != null && !thePlayer.isDead()) {
//                    thePlayer.getPhases().setCurrentID(); // 将要受到伤害
//                }
//            }
//        }
//
//    }
//}
