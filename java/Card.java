public class Card {
    private String Question;
    private boolean Answer;

    public Card(String q, boolean a){
        this.Question = q;
        this.Answer = a;
    }
    
    public boolean answer(){
        return Answer;
    }

    @Override
    public String toString() {
    return "Card{" +
           "Question ='" + Question + '\'' +
           ", Answer =" + Answer +
           '}';
    }   
    
}
