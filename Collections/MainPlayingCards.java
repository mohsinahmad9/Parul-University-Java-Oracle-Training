/*Playing cards during travel is a fun-filled experience. For this game, they wanted to collect all four unique symbols. Can you help these guys to collect unique symbols from a set of cards? 
Create Card class with attributes symbol and number. From our main method collect each card details (symbol and number) from the user. Collect all these cards in a set, since the set is used to store unique values or objects. Cards need to be compared with each other to identify whether both the cards are the same symbol. For this, we need to implement equals method to tell whether both the cards are same or not. 
Once we collect all four different symbols display the first occurrence of card details in alphabetical order.

Input format :
Input a card symbol

Input a card number

Repeat

Output format :
Four symbols gathered in N cards

Cards in set
*/
public class Card {
    private String symbol;
    private int number;

    public Card(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getNumber() {
        return number;
    }

    // Two cards are equal if their symbols are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Card other = (Card) obj;
        return this.symbol.equals(other.symbol);
    }

    @Override
    public int hashCode() {
        return symbol.hashCode();
    }

    @Override
    public String toString() {
        return symbol + " " + number;
    }
}

import java.util.*;

public class MainPlayingCards {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // LinkedHashSet keeps insertion order (first occurrence)
        Set<Card> cardSet = new LinkedHashSet<>();

        int totalCards = 0;

        // Keep reading until we get 4 unique symbols
        while (cardSet.size() < 4) {
            String symbol = sc.next();
            int number = sc.nextInt();

            Card card = new Card(symbol, number);
            cardSet.add(card);   // Set will use equals() to avoid duplicate symbols
            totalCards++;
        }

        System.out.println("Four symbols gathered in " + totalCards + " cards");

        // Convert set to list for sorting
        List<Card> list = new ArrayList<>(cardSet);

        // Sort by symbol alphabetically
        Collections.sort(list, new Comparator<Card>() {
            @Override
            public int compare(Card c1, Card c2) {
                return c1.getSymbol().compareTo(c2.getSymbol());
            }
        });

        System.out.println("Cards in set are:");
        for (Card c : list) {
            System.out.println(c.getSymbol() + " " + c.getNumber());
        }

        sc.close();
    }
}