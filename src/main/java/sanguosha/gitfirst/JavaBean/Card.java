package sanguosha.gitfirst.JavaBean;

public  class Card {
    private String name;
    private CardColor color;
    private CardRank rank;
    private CardType type;

    public Card(String name) {
        this.name = name;
    }
    public Card() {

    }
    public String getName() {
        return name;
    }

    public CardColor getColor() {
        return CardColor.DIAMOND;
    }
}