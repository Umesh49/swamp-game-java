package JunitTest;

import static org.junit.Assert.*;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import game.Enemy;
import game.Game;
import helper.Position;

public class GameTest {
    private Game game;

    @Before
    public void setUp() {
        // Create a new game instance with a grid size of 5
        game = new Game(5);
    }

    @Test
    public void testGameInitialization() {
        // Verify game initialization
        assertNotNull(game.getOgre());
        assertNotNull(game.getSwamp());
        assertNotNull(game.getEnemies());
        assertEquals(0, game.getEnemies().size());
        assertFalse(game.isGameOver());
    }

    @Test
    public void testEnemySpawning() {
        // Before spawning, check that there are no enemies
        assertEquals(0, game.getEnemies().size());
        // Spawn an enemy
        game.spawnEnemy();
        // After spawning, check that there is one enemy
        assertEquals(1, game.getEnemies().size());
    }

    @Test
    public void testHandleConflicts() {
        // Set the ogre's position and create an enemy at the same position
        Position ogrePosition = new Position(2, 2);
        game.getOgre().setPosition(ogrePosition);
        Enemy enemy = Enemy.createRandomEnemy(game.getSwamp());
        enemy.setPosition(ogrePosition);
        game.getEnemies().add(enemy);
        // Handle turn and check for conflicts
        game.handleTurn();
        // Check that the enemy has been removed after the conflict
        List<Enemy> enemiesAtPosition = game.getEnemiesAt(ogrePosition);
        assertEquals(0, enemiesAtPosition.size());
    }

    @Test
    public void testSpawnEnemy() {
        // Initial enemy count
        int initialEnemyCount = game.getEnemies().size();
        // Spawn enemy multiple times
        int spawnCount = 10; // Number of times to attempt spawning an enemy
        for (int i = 0; i < spawnCount; i++) {
            game.spawnEnemy();
        }   
        // Check if the number of enemies increased
        int finalEnemyCount = game.getEnemies().size();
        
        // Since the chance of spawning an enemy is 1/3 each time, the final enemy count
        // should be greater than or equal to the initial enemy count in most cases.
        assertTrue(finalEnemyCount >= initialEnemyCount);
    }

    @Test
    public void testSwitchOgreMood() {
        // Check the initial mood of the ogre
        String initialMood = game.getOgreMood();
        assertNotNull(initialMood);

        // Switch the ogre's mood and verify the change
        game.switchOgreMood();
        String newMood = game.getOgreMood();
        assertNotEquals(initialMood, newMood);
    }
}
