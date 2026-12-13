	package helper;
	
	import java.io.*;
	import game.Game;
	
	public class SaveLoad {
	
	    private static final String SAVE_FILE = "savegame.dat"; 
	
	    public static void saveGame(Game game) {
	        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
	            oos.writeObject(game);
	            System.out.println("Game saved successfully.");
	        } catch (IOException e) {
	            System.err.println("Error saving the game: " + e.getMessage());
	        }
	    }
	
	    public static Game loadGame() {
	        Game game = null;
	        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
	            game = (Game) ois.readObject();
	            System.out.println("Game loaded successfully.");
	        } catch (FileNotFoundException e) {
	            System.out.println("No saved game file found.");
	        } catch (IOException | ClassNotFoundException e) {
	            System.err.println("Error loading the game: " + e.getMessage());
	        }
	        return game;
	    }
	
	}
