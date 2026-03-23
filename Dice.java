import java.util.Random;
public class Dice{
    private final Random random = new Random();
    private final int MAX_VALUE = 6;
    private final int MIN_VALUE = 1;

    public int roll() {
        return random.nextInt((MAX_VALUE - MIN_VALUE) + 1) + MIN_VALUE;
    }
}