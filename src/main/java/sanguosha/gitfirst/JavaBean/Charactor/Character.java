package sanguosha.gitfirst.JavaBean.Charactor;

/*
武将卡作为player的一个属性，提供hp和技能
alive状态，card和equipment等是player自带，在此为方便运行先虚设
 */


import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.JavaBean.CardColor;
import sanguosha.gitfirst.logic.Sanguosha.Player;

import java.util.ArrayList;

public class Character {
    public Player player;//玩家
    public int skillId;//技能id,决定发动哪个技能

    public int getHp() {
        return Hp;
    }

    public int Hp;//血量上限



    public boolean isAlive;//存活状态(虚设)
    public ArrayList<Card> card;//象征手牌(虚设)
    public Equipment weaponsslot;//武器栏(虚设)
    public Equipment column;//防具栏(虚设)
    public boolean sha;//出杀限制(虚设)
    public CardColor cardColor;//花色(虚设)



    //初始化武将状态(还需要写个地主血量+1的函数，以及手牌函数)
    public Character(int maxhp) {
        this.Hp = maxhp;
        isAlive = true;
        sha=true;
    }

    //传入玩家对象
    public void setPlayer(Player player) {
        this.player=player;
    }

    //技能(武将发动技能函数)
    public void takeAction(int sid) {

    }
}
