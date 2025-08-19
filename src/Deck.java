package blackjack.src;
import java.util.ArrayList;
public class Deck {
    private ArrayList<Card> deck;
    
    public Deck() {
        deck = new ArrayList<>();
        for (Rank r : blackjack.src.Rank.values()) {
            for (Suit s : blackjack.src.Suit.values()) {
                deck.add(new Card(r, s));
            }
        }
    }
    public Card draw() {
        Card retCard = deck.get(0);
        deck.remove(0);
        return retCard;
    }
    public String printString() {
        return deck.toString();
    }
}
