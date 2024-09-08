package sanguosha.gitfirst.JavaBean.RealCard.Arms;

import sanguosha.gitfirst.JavaBean.Card;

public class Horse extends Card {
    private int ID;
    private String name;
    private int type;
    private void PutOn(){
        //根据数据库填充(装备时发动效果) type=1 是减一马 type=2是加一马
        //根据数据库填充（失去时发动效果）
        //if(type=1)
        // player.distance-1
        //else
        //player.distance+1
    }

    private void PutDown(){
        //根据数据库填充（失去时发动效果）
        //if(type=1)
        // player.distance+1
        //else
        //player.distance-1
    }
}
