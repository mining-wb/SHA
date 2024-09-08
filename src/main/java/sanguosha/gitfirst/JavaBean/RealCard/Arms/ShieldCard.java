package sanguosha.gitfirst.JavaBean.RealCard.Arms;

import sanguosha.gitfirst.JavaBean.Card;

public class ShieldCard extends Card {
    String name;
    int ID,SkillID;

    public void Skill(int ID){
        //根据数据库填充（主动发动）
        ShieldSkill.Activate(SkillID);
    }
}
