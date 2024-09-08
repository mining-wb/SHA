package sanguosha.gitfirst.logic.Phases;

import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class EndPhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        Player nxt = Game.getPlayerArr()[tmp.getNextId()];
        nxt.setCurrentID(1);
    }
}
