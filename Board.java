import java.util.*;

public class Board{
    private final int dimension;
    private final int totalCells;
    private final Map<Integer, BoardEntity> entities;

    public Board(int n){
        this.dimension = n;
        this.totalCells = n*n;
        this.entities = new HashMap<>();
        initializeEntities(n);
    }

    private void initializeEntities(int n){
        Random random = new Random();
        Set<Integer> usedCells = new HashSet<>();
        
        usedCells.add(1);
        usedCells.add(totalCells);

        for(int i=0; i<n; i++){
            int head, tail;
            do{
                head = random.nextInt(totalCells - 2) + 2; 
                tail = random.nextInt(totalCells - 2) + 2;
            } while (head <= tail || usedCells.contains(head) || usedCells.contains(tail));

            usedCells.add(head);
            usedCells.add(tail);
            entities.put(head, new Snake(head, tail));
        }

        for(int i=0; i<n; i++){
            int start, end;
            do{
                start = random.nextInt(totalCells - 2) + 2;
                end = random.nextInt(totalCells - 2) + 2;
            } while (start >= end || usedCells.contains(start) || usedCells.contains(end));

            usedCells.add(start);
            usedCells.add(end);
            entities.put(start, new Ladder(start, end));
        }
    }

    public int getTotalCells(){
        return totalCells;
    }

    public int getFinalPositionAfterJumps(int position){
        if(entities.containsKey(position)){
            BoardEntity entity = entities.get(position);
            
            if(entity instanceof Snake){
                System.out.println("Bitten by a Snake at " + position + ". Sliding down to " + entity.getEndPosition());
            } else{
                System.out.println("Found a Ladder at " + position + ". Climbing up to " + entity.getEndPosition());
            }
            
            return entity.getEndPosition();
        }
        return position;
    }
}