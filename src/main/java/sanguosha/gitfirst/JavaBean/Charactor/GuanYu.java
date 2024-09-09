//package sanguosha.gitfirst.JavaBean.Charactor;
//import sanguosha.gitfirst.JavaBean.Card;
//
//import java.util.ArrayList;
//import java.util.Iterator;
//import java.util.Scanner;
//
//public class GuanYu extends Character {
//    public GuanYu() {
//        super(4);
//    }
//
//    @Override
//    public void takeAction(int skillId){
//        //武圣,红色可当杀
//        if(skillId==1){
//            ArrayList<Card> redCard = null;//记录红色牌id
//            Iterator<Card> it = card.iterator();//迭代器遍历手牌
//            while(it.hasNext()){
//                //if(it.next().getColor().getValue() == 1 || it.next().getColor().getValue() == 3){
//                    redCard.add(it.next());
//                }
//            }
//            Scanner in = new Scanner(("System.in"));
//            System.out.println("请选择一张红色牌");
//            int i = in.nextInt();//选择一张红色牌
//            //redCard.get(i);//这里需要出牌逻辑,将这张牌以杀的逻辑打出去
//        }
//}
