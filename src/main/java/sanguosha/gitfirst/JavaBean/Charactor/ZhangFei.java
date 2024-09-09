package sanguosha.gitfirst.JavaBean.Charactor;

public class ZhangFei extends Character {

    public ZhangFei() {
        super(4);
    }

    @Override
    public void takeAction(int skillId){
        //咆哮，出杀次数无限制
        if(skillId==1){
            player.setKillNum(10);
        }
    }
}
