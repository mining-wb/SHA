package sanguosha.gitfirst.JavaBean.Charactor;

public class HuangGai extends Character {
    public HuangGai() {
        super(4);
    }

    @Override
    public void takeAction(int skillId) {
        //苦肉,血量-1,摸两张牌
        if(skillId==1){
            hp--;
            //card.add();
            //card.add();
        }
    }
}
