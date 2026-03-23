public class Snake extends BoardEntity{
    public Snake(int startPosition, int endPosition){
        super(startPosition, endPosition);
        if (startPosition <= endPosition){
            throw new IllegalArgumentException("Snake head must be greater than tail.");
        }
    }
}