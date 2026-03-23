public class EasyDifficulty implements DifficultyStrategy{
    @Override
    public boolean canRollAgain(int consecutiveRolls){
        return true;
    }
}