package JunitTest;

import static org.junit.Assert.*;

import java.io.File;
import org.junit.Before;
import org.junit.Test;
import helper.SaveLoad;
import game.Game;

public class SaveLoadTest {
    private Game game;
    @Before
    public void setUp() {
        // Create a game instance with a grid size of 5
        game = new Game(5);
    }
    @Test
    public void testSaveAndLoadGame() {
        // Save the game state
        SaveLoad.saveGame(game);
        // Verify the save file exists
        File saveFile = new File("savegame.dat");
        assertTrue(saveFile.exists());
        // Load the game state
        Game loadedGame = SaveLoad.loadGame();
        // Verify the loaded game is not null
        assertNotNull(loadedGame);
        // Verify that the loaded game state matches the original game state
        // You can check the ogre and enemy positions, grid size, and game over status
        assertEquals(game.getGridSize(), loadedGame.getGridSize());
        assertEquals(game.getOgre().getPosition(), loadedGame.getOgre().getPosition());
        assertEquals(game.getEnemies().size(), loadedGame.getEnemies().size());
    }
    @Test
    public void testSaveLoadExceptions() {
        // Test for file not found and other exceptions
        Game loadedGame = SaveLoad.loadGame();
        // If the save file does not exist, loadedGame should be null and a message should be printed
        assertNull(loadedGame);
    }
    @Test
    public void testFileCleanup() {
        // Save the game state
        SaveLoad.saveGame(game);
        // Verify the save file exists
        File saveFile = new File("savegame.dat");
        assertTrue(saveFile.exists());
        // Clean up by deleting the save file
        saveFile.delete();
        // Verify the save file is deleted
        assertFalse(saveFile.exists());
    }
}
