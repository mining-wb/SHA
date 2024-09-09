package sanguosha.gitfirst.logic.Phases;
import sanguosha.gitfirst.logic.Sanguosha.Player;

import java.util.ArrayList;
public class Phases {
    //五个阶段的循环
    private ArrayList<Phase> roop;
    //当前阶段的ID
    private int currentID;
    //最大阶段数
    private final int MaxN=5;
    //构造函数
    public Phases()
    {
        currentID = 1;
        roop.add(new JudPhase());       //添加判定阶段 0
        roop.add(new AddCardPhase());   //添加摸牌阶段 1
        roop.add(new DoCardPhase());    //添加出牌阶段 2
        roop.add(new LosePhase());      //添加弃牌阶段 3
        roop.add(new OuterPhase());       //添加结束阶段 4
        roop.add(new OuterPhase());       //添加响应阶段 5
    }
    //阶段开始
    public void StartPhases(Player tmp)
    {
        while(currentID<5)
        {
            roop.get(currentID).PhaseStart(tmp);
            roop.get(currentID).PhaseEnd(tmp);
        }
    }

    public void setCurrentID(int i, Player tmp) {
        roop.get(i).PhaseStart(tmp);
        roop.get(i).PhaseEnd(tmp);
    }

}
