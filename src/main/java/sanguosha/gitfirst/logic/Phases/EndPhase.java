package com.logic.Phases;

import com.logic.Sanguosha.Game;
import com.logic.Sanguosha.Player;

public class EndPhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        Player nxt = Game.getPlayerArr()[tmp.getNextId()];
        nxt.setCurrentID(1);
    }
}
