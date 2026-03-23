public class Ladder extends BoardEntity{
    public Ladder(int startPosition, int endPosition){
        super(startPosition, endPosition);
        if (startPosition >= endPosition){
            throw new IllegalArgumentException("Ladder start must be less than end.");
        }
    }
}