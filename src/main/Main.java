package main;
import GUI.GUI;
import game.Game;

public class Main {
    private static final int DEFAULT_GRID_SIZE = 5;

    public static void main(String[] args) {
        int gridSize = getGridSize(args);
        startGUI(gridSize);
    }

    private static int getGridSize(String[] args) {
        if (args.length > 0) {
            try {
                int gridSize = Integer.parseInt(args[0]);
                if (gridSize > 0) {
                    return gridSize;
                } else {
                    System.err.println("Grid size must be positive. Using default grid size.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid grid size provided. Using default grid size.");
            }
        }
        return DEFAULT_GRID_SIZE;
    }

    private static void startGUI(int gridSize) {
        Game game = new Game(gridSize);
        new GUI(game);
    }
}
