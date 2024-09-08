package sanguosha.gitfirst.JavaBean.RealCard;


import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class Taoyuan extends Card {
    static String cardIntroduce = "全体玩家恢复1滴体力值";
    public Taoyuan() {
        super("桃园结义");
    }

    public void use(Player user) {
        System.out.println(user.getName() + " 使用了【" + getName());
        //所有人都生命+1
        for(Player thePlayer : Game.getPlayerArr()) {
            if(thePlayer.getNowHp() != thePlayer.getMaxHp()){
                thePlayer.recoverHP();
            }
        }
    }
}
