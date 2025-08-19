package blackjack.src;

public class Game {
    private Hand playerHand;
    private Hand dealerHand;
    private Deck deck;

    public Game() {
        deck = new Deck();
        playerHand = new Hand(deck);
        dealerHand = new Hand(deck);
    }
    public Hand getPlayerHand() {
        return playerHand;
    }
    public Hand getDealerHand() {
        return dealerHand;
    }
}
