package blackjack.src;

public class Card {
    private Rank rank;
    private Suit suit;
    
    public Card (Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public String getRank() {
        return rank.name();
    }

    public String getSuit() {
        return suit.name();
    }

    public String getCardName() {
        return "The " + rank + " of " + suit;
    }
}

enum Rank {
    ACE,
    TWO,
    THREE,
    FOUR,
    FIVE,
    SIX,
    SEVEN,
    EIGHT,
    NINE,
    TEN,
    JACK,
    QUEEN,
    KING
}
enum Suit {
    SPADES,
    HEARTS,
    DIAMONDS,
    CLUBS
}
