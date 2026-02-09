import java.util.List;
import java.util.ArrayList;

public class RecentMistakesFirstSorter implements CardOrganizer {

@Override
public List<Card> organize(List<Card> cards){
    List<Card> organizedCards = new ArrayList<>();

    for(Card c : cards){
        if(!c.answer()){
            organizedCards.add(c);
        }
    }

    for(Card c : cards){
        if(c.answer()){
            organizedCards.add(c);
        }
    }
    return organizedCards;
}

}