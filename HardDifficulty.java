public class HardDifficulty implements DifficultyStrategy{
    @Override
    public boolean canRollAgain(int consecutiveRolls){
        return consecutiveRolls < 3; 
    }
}