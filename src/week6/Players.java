package week6;

import java.util.ArrayList;
import java.util.List;

public class Players {

	private List<Card> hand = new ArrayList<>();  // All the cards this player is holding
    private int score;                            // The number of rounds they've won
    private String name;                          // The player's name

    // Constructor - sets the name and starts the score at 0
    public Players(String name) {
        this.name = name;
        this.score = 0;
    }

    // Prints the player's name and all their cards
    public void describe() {
        System.out.println(name + "'s hand:");
        for (Card card : hand) {
            card.describe();   //Use the card's describe method to show each card
        }
    }

    // Removes and returns the top card from the player's hand
    public Card flip() {
        return hand.remove(0);
    }

    // Draws the top card from the deck and adds it to this player's hand
    public void draw(Deck deck) {
        hand.add(deck.draw());
    }

    // Adds 1 point to the player's score
    public void incrementScore() {
        score++;
    }

    // Getter for score
    public int getScore() {
        return score;
    }

    // Getter for name
    public String getName() {
        return name;
    }
}
