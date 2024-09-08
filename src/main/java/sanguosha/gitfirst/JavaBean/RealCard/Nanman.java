package sanguosha.gitfirst.JavaBean.RealCard;

import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class Nanman extends Card {
    static String cardIntroduce = "除你以外的其他玩家需依次打出一张【杀】，否则受到一点伤害";
    public Nanman() {
        super("南蛮入侵");
    }
    public void use(Player user){
        System.out.println(user.getName() + " 使用了【" + getName());

        for(Player thePlayer : Game.getPlayerArr()) {
            if(thePlayer.getId()!=user.getId()){//除本人外
                if (thePlayer != null && !thePlayer.isDead()) {
                    thePlayer.getPhases().setCurrentID(1); // 将要出杀
                }
            }
        }

    }
}
