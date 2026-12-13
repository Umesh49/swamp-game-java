package game;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JOptionPane;

import GUI.GUI;
import helper.Position;

public class Game implements Serializable {
    private Ogre ogre;
    public Swamp swamp;
    private List<Enemy> enemies;
    private boolean gameOver;
    private int gridSize;

    public Game(int gridSize) {
        this.gridSize = gridSize;
        swamp = new Swamp(gridSize);
        ogre = new Ogre(swamp, getNonZeroInitialPosition());
        enemies = new ArrayList<>();
        gameOver = false;
    }

    private Position getNonZeroInitialPosition() {
        Random random = new Random();
        List<Position> possiblePositions = swamp.getPossiblePositions();
        
        // Remove the position (0,0) from possible positions
        possiblePositions.remove(new Position(0, 0));
        
        // Return a random position from the remaining possible positions
        return possiblePositions.get(random.nextInt(possiblePositions.size()));
    }
    
    public int getGridSize() {
        return gridSize;
    }

    // handle the game turn
    public void handleTurn() {
        if (isGameOver()) {
            return;
        }
        
        // Calculate the new position of the ogre
        Position newOgrePosition = ogre.calculateNewPosition();
        
        // Calculate the new positions of enemies
        List<Position> newEnemyPositions = new ArrayList<>();
        for (Enemy enemy : enemies) {
            Position newEnemyPosition = enemy.calculateNewPosition();
            newEnemyPositions.add(newEnemyPosition);
        }
        
        // Handle conflicts between the ogre and enemies
        handleConflicts(newOgrePosition, newEnemyPositions);
        
        // If the game is over, return
        if (isGameOver()) {
            return;
        }
        
        // Update the grid with the new positions of the ogre and enemies
        updateGrid(newOgrePosition, newEnemyPositions);
        
        // spawn new enemies
        spawnEnemy();
    }

 // update the grid with new positions of the ogre and enemies
    public void updateGrid(Position newOgrePosition, List<Position> newEnemyPositions) {
        // Update the ogre's position on the grid
        swamp.updateOgrePosition(ogre, newOgrePosition);
        
        // Update the positions of enemies on the grid
        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            Position newEnemyPosition = newEnemyPositions.get(i);
            
            // Update the enemy's position on the grid
            swamp.updateEnemyPosition(enemy, newEnemyPosition);
        }
    }

    // handle conflicts between the ogre and enemies
    private void handleConflicts(Position newOgrePosition, List<Position> newEnemyPositions) {
        // Check if the new ogre position conflicts with any enemy position
        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            Position newEnemyPosition = newEnemyPositions.get(i);
            
            // Check if the new ogre position matches the new enemy position
            if (newOgrePosition.equals(newEnemyPosition)) {
                // Handle conflict based on the game rules
                checkConflict();
                
                // If game is over, stop further checks
                if (isGameOver()) {
                    return;
                }
            }
        }
    }

    // check conflicts and handle game over
    public void checkConflict() {
        Position ogrePosition = ogre.getPosition();
        List<Enemy> enemiesAtOgrePosition = swamp.getEnemiesAt(ogrePosition);
        
        int enemyCount = enemiesAtOgrePosition.size();
        boolean isOgreGrumpy = ogre.isGrumpy();
        
        // Determine the number of enemies needed to defeat the ogre
        int requiredEnemyCountToKillOgre = isOgreGrumpy ? 3 : 2;
        
        // Check if the game is over or enemies should be removed
        if (enemyCount >= requiredEnemyCountToKillOgre) {
            gameOver = true;
            displayNotification("Game Over! The ogre was killed by enemies.");
        } else {
            for (Enemy enemy : enemiesAtOgrePosition) {
                enemies.remove(enemy);
                swamp.removeGameObjectFromGrid(enemy);
            }
            displayNotification("Enemy killed! The ogre defended itself.");
        }
    }
    

    // set the game over state
       public void setGameOver(boolean gameOverState) {
           this.gameOver = gameOverState;
           if (gameOverState) {
               displayNotification("Game Over! The ogre was killed by enemies.");
           }
       }
       
       // display notifications using JOptionPane
       public void displayNotification(String message) {
           JOptionPane.showMessageDialog(null, message);
       }
       
    // Getter for the ogre's mood
    public String getOgreMood() {
        return ogre.isGrumpy() ? "Grumpy" : "Passive";
    }

    // switch the ogre's mood
    public void switchOgreMood() {
        ogre.switchMood();
        System.out.println("Ogre mood changed to: " + getOgreMood());
    }

    //return the required number of enemies to kill the ogre
    public int getRequiredEnemyCountToKillOgre() {
        return ogre.isGrumpy() ? 3 : 2;
    }
    

    // spawn new enemies with a probability
    public void spawnEnemy() {
        Random random = new Random();
        int chance = random.nextInt(3);
        
        // 1/3 chance of spawning an enemy
        if (chance == 0) {
            Enemy enemy = Enemy.createRandomEnemy(swamp);
            enemies.add(enemy);
            swamp.addEnemyToGrid(enemy);
        }
    }

    // check if the game is over
    public boolean isGameOver() {
        return gameOver;
    }


    // Getter for the ogre
    public Ogre getOgre() {
        return ogre;
    }

    // Getter for the list of enemies
    public List<Enemy> getEnemies() {
        return enemies;
    }


 //retrieve a list of enemies at a specified position
    public List<Enemy> getEnemiesAt(Position position) {
        List<Enemy> enemiesAtPosition = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.getPosition().equals(position)) {
                enemiesAtPosition.add(enemy);
            }
        }
        return enemiesAtPosition;
    }


    // remove the enemies at the specified position
    public void removeEnemiesAt(Position position) {
        List<Enemy> enemiesAtPosition = getEnemiesAt(position);
        enemies.removeAll(enemiesAtPosition);
        for (Enemy enemy : enemiesAtPosition) {
            swamp.removeGameObjectFromGrid(enemy);
        }
    }

    
    public Swamp getSwamp() {
        return swamp;
    }

}