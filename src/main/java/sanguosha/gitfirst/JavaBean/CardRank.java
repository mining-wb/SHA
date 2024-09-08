package sanguosha.gitfirst.JavaBean;

public enum CardRank {
    ACE("A", 1), TWO("2", 2), THREE("3", 3), FOUR("4", 4), FIVE("5", 5), SIX("6", 6), SEVEN("7", 7), EIGHT("8", 8),
    NINE("9", 9), TEN("10", 10), JACK("J", 11), QUEEN("Q", 12), KING("K", 13);

    public String name;
    public int value;

    CardRank(String r, int i) {
        this.name = r;
        this.value = i;
    }

    public String getName() {
        return name;
    }

    public int getValue() {
        return value;
    }
}
