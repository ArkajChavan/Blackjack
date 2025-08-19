package blackjack.src;

public class Hand {
    private int handSize;
    private Card[] hand;
    private Deck deck;

    public Hand(Deck deck) {
        this.deck = deck;
        hand = new Card[12];
        handSize = 0;
    }
    public void drawHand() {
        hand[0] = deck.draw();
        hand[1] = deck.draw();
        handSize +=2;
    }
    public void draw() {
        hand[handSize] = deck.draw();
        handSize++;
    }
    public String printHand() {
        String retVal = "";;
        for (int i = 0; i < handSize; i++) {
            retVal += hand[handSize];
        }
        return retVal;
    }
}
