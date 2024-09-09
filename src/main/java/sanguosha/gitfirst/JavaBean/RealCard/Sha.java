package sanguosha.gitfirst.JavaBean.RealCard;

import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class Sha extends Card {
    static String cardIntroduce = "对指定的一名敌人造成伤害";
    public Sha() {
        super("杀");
    }
    public void use(Player user, Player target) {
        if (target != null && !target.isDead()) {
            System.out.println(user.getName() + " 对 " + target.getName() + " 使用了【" + getName());
        }

        target.getPlayer().setCurrentID(1); // 将要受到伤害(改变状态/阶段)

        //如：0:正常状态  1：将要受伤害  2：受到伤害  3：受到治疗  4：死亡
    }
}