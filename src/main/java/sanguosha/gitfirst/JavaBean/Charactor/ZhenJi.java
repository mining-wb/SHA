package sanguosha.gitfirst.JavaBean.Charactor;

import sanguosha.gitfirst.JavaBean.Card;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ZhenJi extends Character {

    public ZhenJi() {
        super(3);
    }

    @Override
    public void takeAction(int skillId) {
        //洛神，回合开始时进行判定，若判定牌为黑色，获得该牌，且继续判定
        if (skillId == 1) {
            //接入判定系统
            Card blackCard = null;//null要换成接受的判定牌
            while (blackCard.getColor().getValue() == 2 || blackCard.getColor().getValue() == 4) {
                player.getPlayerCard().add(blackCard);
                blackCard = null;
            }
        }


            //倾国,黑色当闪
            if (skillId == 2) {
                ArrayList<Card> blackCard = null;//记录黑色牌id
                Iterator<Card> it = player.getPlayerCard().iterator();//迭代器遍历手牌

                while (it.hasNext()) {
                    if (it.next().getColor().getValue() == 2 || it.next().getColor().getValue() == 4) {
                        blackCard.add(it.next());
                    }
                }
                Scanner in = new Scanner(("System.in"));
                System.out.println("请选择一张黑色牌");
                int i = in.nextInt();//选择一张黑色牌
                blackCard.get(i);//这里需要出牌逻辑,将这张牌以闪的逻辑打出去
            }
        }
    }