package sanguosha.gitfirst.logic.Phases;


import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import sanguosha.gitfirst.JavaBean.Card;
import sanguosha.gitfirst.logic.Sanguosha.Game;
import sanguosha.gitfirst.logic.Sanguosha.Player;

import java.util.ArrayList;

public class AddCardPhase extends Phase{
    @Override
    public void PhaseStart(Player tmp) {
        super.PhaseStart(tmp);
        if(tmp.isCanAdd())
        {
            //后续传入牌堆
            ArrayList<Card> arrayList = new ArrayList<>();
            Game.getCard(tmp,arrayList,2+tmp.getIdentity());

        }
    }
}
