package GUI;

import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.*;

import game.Enemy;
import game.Game;
import game.Ogre;
import helper.Position;
import helper.SaveLoad;

public class GUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private Game game;
    public JFrame frame;
    public JLabel[][] gridLabels;
    public JComboBox<String> moodComboBox;
    public JButton moveButton;
    public boolean gameOverMessageShown = false;
    private JFrame mainFrame;

    public GUI(Game game) {
        this.game = game;
        setupGUI();
        loadSavedGame();
    }

    private void loadSavedGame() {
        int choice = JOptionPane.showConfirmDialog(
            frame,
            "Do you want to load a saved game?",
            "Load Game",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            SaveLoad saveLoad = new SaveLoad();
            Game loadedGame = saveLoad.loadGame();
            if (loadedGame != null) {
                this.game = loadedGame;
                updateGrid();
                checkGameOver();
            }
        }

        updateGrid();
    }

    private void setupGUI() {
        frame = new JFrame("Get Out of My Swamp");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setSize(400, 400);

        frame.setLayout(new BorderLayout());

        // Initialize the grid
        initializeGrid();

        // Initialize control panel
        initializeControlPanel();

        // Add window listener for close events
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleWindowClosing();
            }
        });

        frame.setVisible(true);
        updateGrid();
    }

    private void initializeGrid() {
        // Get the size from the Game class
        int size = game.getGridSize();  // Assuming game.getSize() method returns the grid size
        gridLabels = new JLabel[size][size];
        JPanel gridPanel = new JPanel(new GridLayout(size, size));

        // Initialize each grid label and add to the grid panel
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                // Initialize grid label
                gridLabels[i][j] = new JLabel("", SwingConstants.CENTER);
                gridLabels[i][j].setFont(new Font("Arial", Font.PLAIN, 24));
                gridPanel.add(gridLabels[i][j]);
            }
        }

        frame.add(gridPanel, BorderLayout.CENTER);
    }

    private void initializeControlPanel() {
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        // Combo box for selecting the ogre's mood
        moodComboBox = new JComboBox<>(new String[]{"Passive", "Grumpy"});
        moodComboBox.setPreferredSize(new Dimension(120, 30));
        moodComboBox.addActionListener(e -> handleMoodSelection());

        // Button for moving the ogre
        moveButton = new JButton("Move Ogre");
        moveButton.setPreferredSize(new Dimension(120, 30));
        moveButton.addActionListener(e -> handleMoveButton());

        // Add controls to the panel
        controlPanel.add(moodComboBox);
        controlPanel.add(moveButton);

        // Add the control panel to the bottom of the frame
        frame.add(controlPanel, BorderLayout.SOUTH);
    }

    public void handleMoodSelection() {
        String selectedMood = (String) moodComboBox.getSelectedItem();
        if (selectedMood.equals("Passive") && game.getOgre().isGrumpy()) {
            game.switchOgreMood();
        } else if (selectedMood.equals("Grumpy") && !game.getOgre().isGrumpy()) {
            game.switchOgreMood();
        }
    }

    public void handleMoveButton() {
        if (game.isGameOver()) {
            System.out.println("Game is already over. No further movements allowed.");
            return;
        }

        // Handle the turn (make movements)
        game.handleTurn();

        // Update the grid
        updateGrid();

        // Check if the ogre and enemies are at the same position
        Position ogrePosition = game.getOgre().getPosition();
        List<Enemy> enemiesAtOgrePosition = game.getEnemiesAt(ogrePosition);

        // Handle conflict scenarios
        int requiredEnemyCountToKillOgre = game.getRequiredEnemyCountToKillOgre();
        if (enemiesAtOgrePosition.size() >= requiredEnemyCountToKillOgre) {
            // Game over if the number of enemies at ogre's position is equal to or greater than the required count
            game.setGameOver(true);
            moveButton.setEnabled(false);
            JOptionPane.showMessageDialog(frame, "Game Over! The ogre was killed by enemies.");
            return; // Exit the method to prevent further actions
        }

        // Handle remaining enemies at the ogre's position
        Set<Position> handledPositions = new HashSet<>();
        for (Enemy enemy : enemiesAtOgrePosition) {
            Position enemyPosition = enemy.getPosition();

            // If enemy position matches ogre's position and has not been handled
            if (ogrePosition.equals(enemyPosition) && !handledPositions.contains(enemyPosition)) {
                // Mark the enemy as handled
                handledPositions.add(enemyPosition);

                // Handle enemy at the ogre's position
                gridLabels[enemyPosition.getRow()][enemyPosition.getCol()].setText(enemy.getName() + " (killed)");

                // Add ogre at enemy's location with the enemy name and mark as killed
                gridLabels[enemyPosition.getRow()][enemyPosition.getCol()].setText(
                    game.getOgre().getName() + " (" + enemy.getName() + " killed)"
                );
            }
        }

        // Update remaining enemy count
        game.removeEnemiesAt(ogrePosition);

        // Display information about remaining enemies
        System.out.println("Number of enemies: " + game.getEnemies().size());
    }

    public void handleWindowClosing() {
        if (game.isGameOver()) {
            frame.dispose();
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            frame,
            "Do you want to save the game before quitting?",
            "Save Game",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            SaveLoad saveLoad = new SaveLoad();
            saveLoad.saveGame(game);
        }
        frame.dispose();
    }

    public void updateGrid() {
        if (gridLabels == null) {
            return;
        }

        clearGrid();

        Ogre ogre = game.getOgre();
        List<Enemy> enemies = game.getEnemies();

        // Update ogre position on the grid
        Position ogrePosition = ogre.getPosition();
        if (ogrePosition != null) {
            int ogreRow = ogrePosition.getRow();
            int ogreCol = ogrePosition.getCol();
            gridLabels[ogreRow][ogreCol].setText("Ogre");
            System.out.println("Ogre position updated to: (" + ogreRow + ", " + ogreCol + ")");
        }

        // Update enemy positions on the grid
        for (Enemy enemy : enemies) {
            Position pos = enemy.getPosition();
            if (pos != null) {
                int enemyRow = pos.getRow();
                int enemyCol = pos.getCol();
                gridLabels[enemyRow][enemyCol].setText(enemy.getName());
                System.out.println("Enemy position updated to: (" + enemyRow + ", " + enemyCol + ") with name: " + enemy.getName());
            }
        }
    }

    void clearGrid() {
        int size = game.getGridSize();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                // Set the text of each label to display its coordinates
                gridLabels[i][j].setText(i + "" + j);
            }
        }
    }


    public void checkGameOver() {
        if (game.isGameOver() && !gameOverMessageShown) {
            gameOverMessageShown = true;
            moveButton.setEnabled(false);
            JOptionPane.showMessageDialog(frame, "Game Over!");
        }
    }

    public void displayNotification(String message) {
        JOptionPane.showMessageDialog(mainFrame, message);
    }
}
