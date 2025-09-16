package week6;

public class Card {
	
	private int value;    // The number value of the card (2-14 where 11=Jack, 12=Queen, 13=King, 14=Ace)
    private String name;  // The name of the card like "Ace of Hearts"

    // Constructor - called when you create a new Card object
    public Card(int value, String name) {
        this.value = value;   // Set this card's value
        this.name = name;     // Set this card's name
    }

    // Getter - returns the value of this card
    public int getValue() {
        return value;
    }

    // Setter - allows you to change the value
    public void setValue(int value) {
        this.value = value;
    }

    // Getter - returns the card's name
    public String getName() {
        return name;
    }

    // Setter - allows you to change the card's name
    public void setName(String name) {
        this.name = name;
    }

    // Prints out the card's name and its numeric value
    public void describe() {
        System.out.println(name + " (Value: " + value + ")");
    }

}
