package sanguosha.gitfirst.JavaBean.Charactor;

public class LvMeng extends Character{
    public LvMeng() {
        super(4);
    }

    @Override
    public void takeAction(int skillId){
        if(skillId == 1){
            if(player.getKillNum() != 0){
                player.setCurrentID(4);
            }
        }
    }
}
