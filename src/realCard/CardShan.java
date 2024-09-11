package realCard;

import javax.swing.ImageIcon;

import card.Card;
import card.CardColor;
import card.CardRank;
import card.CardType;
import game.GameJFrame;
import player.PlayerState;

public class CardShan extends Card{

	static String cardIntroduce = "躲避敌方的杀";
	
	public CardShan(CardColor color, CardRank rank, GameJFrame m, boolean up) {
		super("闪", color, rank, CardType.BASE, PlayerState.NONE,cardIntroduce, m, up);
		// TODO Auto-generated constructor stub
	}
	
	public void turnFront() {
		this.setIcon(new ImageIcon("src/images/kshan.png"));
		super.turnFront();
	}

}
