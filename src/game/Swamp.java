package game;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import helper.GameObject;
import helper.Position;

public class Swamp implements Serializable {
    private int size;
    public List<GameObject>[][] grid;

    public Swamp(int size) {
        this.size = size;
        grid = new List[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new ArrayList<>();
            }
        }
    }

    // check if a position is valid within the grid size
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    // Get possible moves for a position on the grid
    public List<Position> getPossibleMoves(Position position) {
        List<Position> moves = new ArrayList<>();
        int row = position.getRow();
        int col = position.getCol();

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1}, {0, 1},
            {1, -1}, {1, 0}, {1, 1}
        };

        for (int[] direction : directions) {
            int newRow = row + direction[0];
            int newCol = col + direction[1];

            if (isValidPosition(newRow, newCol)) {
                moves.add(new Position(newRow, newCol));
            }
        }

        return moves;
    }

    // Get possible positions on the grid
    public List<Position> getPossiblePositions() {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                positions.add(new Position(row, col));
            }
        }
        return positions;
    }

    // Add a game object to the grid
    public void addGameObjectToGrid(GameObject gameObject) {
        Position position = gameObject.getPosition();
        grid[position.getRow()][position.getCol()].add(gameObject);
    }

    // Remove a game object from the grid
    public void removeGameObjectFromGrid(GameObject gameObject) {
        Position position = gameObject.getPosition();
        grid[position.getRow()][position.getCol()].remove(gameObject);
    }

    // Update the enemy's position on the grid
    public void updateEnemyPosition(Enemy enemy) {
        Position oldPosition = enemy.getPosition();
        enemy.move();
        Position newPosition = enemy.getPosition();

        grid[oldPosition.getRow()][oldPosition.getCol()].remove(enemy);
        grid[newPosition.getRow()][newPosition.getCol()].add(enemy);
    }
    
 // update the ogre's position on the grid
    public void updateOgrePosition(Ogre ogre, Position newPosition) {
        Position oldPosition = ogre.getPosition();

        // Remove the ogre from its old position on the grid
        grid[oldPosition.getRow()][oldPosition.getCol()].remove(ogre);

        // Update the ogre's position to the new position
        ogre.setPosition(newPosition);

        // Add the ogre to its new position on the grid
        grid[newPosition.getRow()][newPosition.getCol()].add(ogre);
    }

    // update the enemy's position on the grid
    public void updateEnemyPosition(Enemy enemy, Position newPosition) {
        Position oldPosition = enemy.getPosition();

        // Remove the enemy from its old position on the grid
        grid[oldPosition.getRow()][oldPosition.getCol()].remove(enemy);

        // Update the enemy's position to the new position
        enemy.setPosition(newPosition);

        // Add the enemy to its new position on the grid
        grid[newPosition.getRow()][newPosition.getCol()].add(enemy);
    }


    public void moveEnemies() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                // Get all game objects at the current position
                List<GameObject> gameObjects = grid[row][col];

                // Process each game object
                for (GameObject gameObject : gameObjects) {
                    // Check if the game object is an enemy and if it can move
                    if (gameObject instanceof Enemy && ((Enemy) gameObject).canMove()) {
                        Position oldPosition = gameObject.getPosition(); // Save old position
                        
                        // Move the enemy
                        gameObject.move();
                        
                        Position newPosition = gameObject.getPosition(); // Get new position
                        
                        // Update the grid: remove the enemy from its old position
                        grid[oldPosition.getRow()][oldPosition.getCol()].remove(gameObject);
                        
                        // Check if the enemy is moving away from position (0, 0)
                        if (oldPosition.getRow() == 0 && oldPosition.getCol() == 0 && !grid[0][0].contains(gameObject)) {
                            // Clear the list at position (0, 0) as it is now empty
                            grid[0][0].clear();
                        }
                        
                        // Add the enemy to its new position on the grid
                        grid[newPosition.getRow()][newPosition.getCol()].add(gameObject);
                        
                        // Print the enemy's move (row and col directly)
                        System.out.println("Enemy moved from (" + oldPosition.getRow() + ", " + oldPosition.getCol() + ") to (" + newPosition.getRow() + ", " + newPosition.getCol() + ")");
                    }
                }
            }
        }
    }

    // Get a list of enemies at a given position
    public List<Enemy> getEnemiesAt(Position position) {
        List<Enemy> enemiesAtPosition = new ArrayList<>();
        List<GameObject> gameObjectsAtPosition = grid[position.getRow()][position.getCol()];

        for (GameObject gameObject : gameObjectsAtPosition) {
            if (gameObject instanceof Enemy) {
                enemiesAtPosition.add((Enemy) gameObject);
            }
        }

        return enemiesAtPosition;
    }

    public void updateOgrePosition(Ogre ogre) {
        // Store the old and new positions of the ogre
        Position oldPosition = ogre.getPreviousPosition();
        Position newPosition = ogre.getPosition();

        // Remove the ogre from the old position in the grid
        grid[oldPosition.getRow()][oldPosition.getCol()].remove(ogre);

        // Add the ogre to the new position in the grid
        List<GameObject> gameObjectsAtNewPosition = grid[newPosition.getRow()][newPosition.getCol()];
        gameObjectsAtNewPosition.add(ogre);

        // Print the ogre's movement for debugging purposes
        System.out.println("Ogre moved from (" + oldPosition.getRow() + ", " + oldPosition.getCol() + ") to (" + newPosition.getRow() + ", " + newPosition.getCol() + ")");

        // Check for enemies at the new position and eliminate them
        List<Enemy> enemiesAtNewPosition = getEnemiesAt(newPosition);
        for (Enemy enemy : enemiesAtNewPosition) {
            // Eliminate the enemy and remove it from the grid
            grid[newPosition.getRow()][newPosition.getCol()].remove(enemy);
            System.out.println("Ogre eliminated an enemy at (" + newPosition.getRow() + ", " + newPosition.getCol() + ")");
        }
    }

    // Add an enemy to the grid at position (0, 0)
    public void addEnemyToGrid(Enemy enemy) {
        Position position = new Position(0, 0); // Define the position (0, 0)

        // Check if the position (0, 0) is empty
        if (grid[0][0].isEmpty()) {
            // Set the enemy's position to (0, 0)
            enemy.setPosition(position);

            // Add the enemy to the grid at (0, 0)
            grid[0][0].add(enemy);

            // Enable the ability for the enemy to move
            enemy.setCanMove(true);

            // Exit the method as the enemy has been added
            return;
        } else {
            // If position (0, 0) is occupied, try to find another empty position
            List<Position> possiblePositions = getPossiblePositions();
            for (Position pos : possiblePositions) {
                if (grid[pos.getRow()][pos.getCol()].isEmpty()) {
                    // Set the enemy's position to the empty position
                    enemy.setPosition(pos);
                    
                    // Add the enemy to the grid at the new position
                    grid[pos.getRow()][pos.getCol()].add(enemy);
                    
                    // Enable the ability for the enemy to move
                    enemy.setCanMove(true);
                    
                    // Exit the method as the enemy has been added
                    return;
                }
            }
            System.out.println("Unable to add enemy: No empty positions found.");
        }
    }
}
