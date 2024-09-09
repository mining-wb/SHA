package sanguosha.gitfirst.JavaBean.RealCard;

import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class Shan extends Card {
    static String cardIntroduce = "躲避敌方的杀";
    public Shan() {
        super("闪");
    }

    public void use(Player user){
        user.getPlayer().setCurrentID(1);
    }

}
