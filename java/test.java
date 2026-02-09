import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args) {
        List<Card> cards = new ArrayList<>();
        cards.add(new Card("A",false));
        cards.add(new Card("B", true));
        cards.add(new Card("C", false));
        cards.add(new Card("D", false));

        System.out.println("Before organizing the card:");
        
        for(Card c : cards){
            System.out.println(c.toString());
        }
        
        CardOrganizer org = new RecentMistakesFirstSorter();
        cards = org.organize(cards);

        System.out.println("\n \n After organizing the card:");

        for(Card c : cards){
            System.out.println(c.toString());
        }

    }
    
} 
