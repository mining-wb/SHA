package sanguosha.gitfirst.JavaBean.RealCard;

import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class Tao extends Card {
    static String cardIntroduce = "恢复1滴体力值";
    public Tao() {
        super("桃");
    }

    public void use(Player user, Player target){
        System.out.println(user.getName() + " 对 " + target.getName() + " 使用了【" + getName());

        if(target.getNowHp() != target.getMaxHp()){
            target.recoverHP();
        }
    }
}
