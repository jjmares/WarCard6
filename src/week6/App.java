package week6;

public class App {

	public static void main(String[] args) {
		
		//STEP 1 Create the deck and two players
		
        Deck deck = new Deck();            // Make a new deck (auto-fills with 52 cards)
        deck.shuffle();                    // Shuffle the deck to randomize the card order
        Players player1 = new Players("Ted");  // Make player 1
        Players player2 = new Players("Frank");  // Make player 2

        //STEP 2: Deal out all 52 cards evenly to each player
        
        for (int i = 0; i < 52; i++) {     // Loop 52 times
            if (i % 2 == 0) {              // Even numbers go to player 1
                player1.draw(deck);        // Player 1 draws one card from the deck
            } else {                       // Odd numbers go to player 2
                player2.draw(deck);        // Player 2 draws one card from the deck
            }
        }

        //STEP 3: Play 26 rounds (each player flips their top card)
        
        for (int i = 0; i < 26; i++) {
            Card card1 = player1.flip();   // Player 1 flips their top card
            Card card2 = player2.flip();   // Player 2 flips their top card

            // Show which cards were played this round
            System.out.println("\nRound " + (i+1));
            System.out.print(player1.getName() + " plays: ");
            card1.describe();   // Show Ted's card
            System.out.print(player2.getName() + " plays: ");
            card2.describe();   // Show Frank's card

            // Compare card values to decide who wins this round
            if (card1.getValue() > card2.getValue()) {
                player1.incrementScore();  // Give player 1 a point
                System.out.println(player1.getName() + " wins this round!");
            } else if (card2.getValue() > card1.getValue()) {
                player2.incrementScore();  // Give player 2 a point
                System.out.println(player2.getName() + " wins this round!");
            } else {
                // If the values are the same, it's a tie
                System.out.println("It's a tie! No points awarded.");
            }

            // Print the updated score after this round
            System.out.println("Score -> " + player1.getName() + ": " + player1.getScore() +
                               " | " + player2.getName() + ": " + player2.getScore());
        }

        //STEP 4: After all rounds are done, print the final results
        
        System.out.println("\n===== FINAL SCORE =====");
        System.out.println(player1.getName() + ": " + player1.getScore());
        System.out.println(player2.getName() + ": " + player2.getScore());

        // Decide who won overall
        if (player1.getScore() > player2.getScore()) {
            System.out.println("Winner: " + player1.getName());
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Winner: " + player2.getName());
        } else {
            System.out.println("It's a DRAW!");
        }
    }
}

