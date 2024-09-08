package sanguosha.gitfirst.JavaBean.RealCard.Arms;


import sanguosha.gitfirst.JavaBean.Card;

public class ArmsCard extends Card {
    private String name;
    private int ID,SkillID,OnID,DownID;
    public void PutOn(){
     //根据数据库填充(装备时发动效果)
     ArmsSkill.PutOn(OnID);
     }

     public void PutDown(){
     //根据数据库填充（失去时发动效果）
     ArmsSkill.PutDown(DownID);
     }


    public void Skill(int ID){
        //根据数据库填充（主动发动）
        ArmsSkill.Activate(SkillID);
    }
}
