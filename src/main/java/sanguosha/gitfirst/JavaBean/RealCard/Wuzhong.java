package sanguosha.gitfirst.JavaBean.RealCard;

import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class Wuzhong extends Card {
    static String cardIntroduce = "出牌阶段，对你使用。摸两张牌。";
    public Wuzhong() {
        super("无中生有");
    }
    public void use(Player user) {
        System.out.println(user.getName() + " 使用了【" + getName());
        user.drawCards(2); // 摸两张牌
    }
}
