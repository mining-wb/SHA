package sanguosha.gitfirst.logic.Phases;

import sanguosha.gitfirst.JavaBean.RealCard.Sha;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class DoCardPhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {//玩家自身，人机1，人机2
        super.PhaseStart(tmp);
        if(tmp.isCanDo())
        {
            int  operation;
            operation=tmp.getOperationID();//通过点击事件传入行为代号
            while(operation!=0)
            {
                operation = tmp.getOperationID();
            }
        }
    }
}
