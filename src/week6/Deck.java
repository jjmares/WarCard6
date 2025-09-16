package week6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
	
	private List<Card> cards = new ArrayList<>();  // This list will hold all the Card objects

    // Constructor - runs automatically when you make a new Deck()
    public Deck() {
        // Possible suits and ranks in a deck
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
        
        // Loop through each suit
        for (String suit : suits) {
            // Loop through each rank
            for (int i = 0; i < ranks.length; i++) {
                int value = i + 2;                       // Convert index (0–12) to value (2–14)
                String name = ranks[i] + " of " + suit;  // Build card name like "Jack of Clubs"
                cards.add(new Card(value, name));        // Add the new card to the deck
            }
        }
    }

    // Shuffle the order of cards randomly
    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Remove and return the top card from the deck
    public Card draw() {
        return cards.remove(0);   // Removes index 0 and returns it
    }

}
