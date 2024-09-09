package sanguosha.gitfirst.JavaBean.Charactor;

import sanguosha.gitfirst.logic.Sanguosha.Game;

public class HuangGai extends Character {
    public HuangGai() {
        super(4);
    }

    @Override
    public void takeAction(int skillId) {
        //苦肉,血量-1,摸两张牌
        if(skillId==1){
            player.setNowHp(player.getNowHp()-1);
            Game.getCard(player,player.getPlayerCard(),2);
        }
    }
}
