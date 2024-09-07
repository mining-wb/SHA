package com.logic.Phases;

import com.logic.Sanguosha.Game;
import com.logic.Sanguosha.Player;

import java.util.ArrayList;

public class AddCardPhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        if(tmp.isCanAdd())
        {
            //后续传入牌堆
            ArrayList<String> arrayList = new ArrayList<>();
            Game.getCard(tmp,arrayList,2+tmp.getIdentity());
        }
    }
}
