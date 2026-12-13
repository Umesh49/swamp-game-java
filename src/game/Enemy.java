package game;

import java.io.Serializable;
import java.util.List;
import java.util.Random;

import helper.GameObject;
import helper.Position;

public abstract class Enemy implements GameObject, Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected Position position;
    protected Swamp swamp;
    protected boolean canMove;

    public Enemy(Swamp swamp) {
        this.swamp = swamp;
        this.canMove = false;
    }

    @Override
    public void move() {
        if (canMove) {
            Position futurePosition = calculateNewPosition();
            position = futurePosition;
        }
    }

    @Override
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position pos) {
        this.position = pos;
    }

    public void setCanMove(boolean canMove) {
        this.canMove = canMove;
    }

    public boolean canMove() {
        return canMove;
    }

    public abstract String getName();

    public static Enemy createRandomEnemy(Swamp swamp) {
        Random random = new Random();
        int enemyType = random.nextInt(3);

        switch (enemyType) {
            case 0:
                return new Snake(swamp);
            case 1:
                return new Parrot(swamp);
            default:
                return new Donkey(swamp);
        }
    }
    
    public Position calculateNewPosition() {
        // Create a Random object to generate random numbers
        Random random = new Random();
        
        // Get a list of possible moves from the current position
        List<Position> possibleMoves = swamp.getPossibleMoves(position);
        
        // If there are possible moves, choose one randomly
        if (!possibleMoves.isEmpty()) {
            // Choose a random move from the list of possible moves
            Position newPosition = possibleMoves.get(random.nextInt(possibleMoves.size()));
            
            // Return the new position
            return newPosition;
        }
        
        return position;
    }

}

// Snake subclass
class Snake extends Enemy {
    public Snake(Swamp swamp) {
        super(swamp);
    }

    @Override
    public String getName() {
        return "Snake";
    }
}

// Parrot subclass
class Parrot extends Enemy {
    public Parrot(Swamp swamp) {
        super(swamp);
    }

    @Override
    public String getName() {
        return "Parrot";
    }
}

// Donkey subclass
class Donkey extends Enemy {
    public Donkey(Swamp swamp) {
        super(swamp);
    }

    @Override
    public String getName() {
        return "Donkey";
    }
}
