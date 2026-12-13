package JunitTest;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import GUI.GUI;

import java.awt.event.WindowEvent;

import game.Enemy;
import game.Game;
import game.Swamp;
import helper.Position;

public class GUITest {

    private Game game;
    private GUI gui;

    @Before
    public void setUp() {
        // Initialize the Game instance and GUI instance
        game = new Game(5);  // You can adjust the grid size as needed
        gui = new GUI(game);
    }

    @Test
    public void testHandleMoodSelection() {
        // Set mood using the combo box
        gui.moodComboBox.setSelectedItem("Passive");
        gui.handleMoodSelection();
        assertFalse(game.getOgre().isGrumpy());  // Ogre should be passive
        gui.moodComboBox.setSelectedItem("Grumpy");
        gui.handleMoodSelection();
        assertTrue(game.getOgre().isGrumpy());  // Ogre should be grumpy
    }

    @Test
    public void testHandleMoveButton() {
        // Test moving the ogre and handling game over conditions
        Position ogrePosition = new Position(2, 2);
        game.getOgre().setPosition(ogrePosition);
        // Create a swamp instance for creating a random enemy
        Swamp swamp = new Swamp(game.getGridSize());
        // Use createRandomEnemy to instantiate a random enemy in the ogre's position
        Enemy enemy = Enemy.createRandomEnemy(swamp);
        enemy.setPosition(ogrePosition);
        game.getEnemies().add(enemy);
        // Handle the move button
        gui.handleMoveButton();
        // Verify game over and move button should be disabled
        assertTrue(game.isGameOver());
        assertFalse(gui.moveButton.isEnabled());
    }

    @Test
    public void testCheckGameOver() {
        // Set game over state in the game
        game.setGameOver(true);
        // Call checkGameOver method
        gui.checkGameOver();
        // Verify game over state and button disabled
        assertTrue(gui.gameOverMessageShown);
        assertFalse(gui.moveButton.isEnabled());
    }

    @Test
    public void testHandleWindowClosing() {
        // Create a window closing event
        WindowEvent event = new WindowEvent(gui, WindowEvent.WINDOW_CLOSING);
        // Call handleWindowClosing method
        gui.handleWindowClosing();
        // Verify that the frame is disposed
        assertFalse(gui.frame.isDisplayable());
    }

    @Test
    public void testUpdateGrid() {
        // Test updating the grid
        Position ogrePosition = new Position(1, 1);
        game.getOgre().setPosition(ogrePosition);
        // Update the grid in the GUI
        gui.updateGrid();
        // Verify ogre's position in the grid
        assertEquals("Ogre", gui.gridLabels[1][1].getText());
        // Create a random enemy and set its position
        Swamp swamp = new Swamp(game.getGridSize());
        Enemy enemy = Enemy.createRandomEnemy(swamp);
        Position enemyPosition = new Position(2, 2);
        enemy.setPosition(enemyPosition);
        game.getEnemies().add(enemy);
        // Update the grid again in the GUI
        gui.updateGrid();
        // Verify the enemy's name at the specified position in the grid
        assertEquals(enemy.getName(), gui.gridLabels[2][2].getText());
    }

}
