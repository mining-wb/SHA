package sanguosha.gitfirst.logic.Phases;


import sanguosha.gitfirst.logic.Sanguosha.Player;

public class LosePhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        if(tmp.getPlayerCard().size()>tmp.getNowHp())
        {
            int rejectNum = tmp.getPlayerCard().size()-tmp.getNowHp();
            //弃牌
            //            for (int i = 0; i < rejectNum; i++)
//            {
//                Card card = tmp.getCard();
//                Game.discardCard(tmp, card, tmp.getPlayerCard(), true);
//            }

        }

        }
    }

