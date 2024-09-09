package sanguosha.gitfirst.logic.Phases;


import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

public class LosePhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        if(tmp.getPlayerCard().size()>tmp.getNowHp())
        {
            int rejectNum = tmp.getPlayerCard().size()-tmp.getNowHp();
            //弃牌
                        for (int i = 0; i < rejectNum; i++)
            {
                Card card = tmp.getPlayerCard().get(1);//i牌被弃掉（需要选择点击事件提供弃掉的牌）
                Game.discardCard(tmp, card, tmp.getPlayerCard(), true);
            }

        }

        }
    }

