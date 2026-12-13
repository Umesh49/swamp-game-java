package game;

import java.io.Serializable;
import java.util.List;
import java.util.Random;

import helper.GameObject;
import helper.Position;

public class Ogre implements GameObject, Serializable {
    private boolean isGrumpy;
    private Position position;
    private Position previousPosition;
    private Swamp swamp;

    public Ogre(Swamp swamp, Position initialPosition) {
        this.swamp = swamp;
        this.isGrumpy = false;
        this.position = initialPosition;
        this.previousPosition = initialPosition;
    }

    public void move() {
        previousPosition = position;
        Random random = new Random();
        List<Position> possibleMoves = swamp.getPossibleMoves(position);
        
        if (!possibleMoves.isEmpty()) {
            position = possibleMoves.get(random.nextInt(possibleMoves.size()));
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
        
        // If there are no possible moves, return the current position (no movement)
        return position;
    }


    public void switchMood() {
        isGrumpy = !isGrumpy;
    }

    public boolean isGrumpy() {
        return isGrumpy;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    public Position getPreviousPosition() {
        return previousPosition;
    }

    @Override
    public String getName() {
        return "Ogre";
    }
    
    public void setPosition(Position newPosition) {
        this.position = newPosition;
    }
}
