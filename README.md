# Get Out Of My Swamp (Java Swing)

Turn-based grid survival game built in Java Swing featuring Ogre & enemy AI movement, binary save/load persistence, and JUnit tests.

## Tech Stack

- Java (Swing / AWT)
- JUnit tests (`src/JunitTest/`)

## Project Structure

```text
swamp-game-java/
└── src/
    ├── main/       # Main entry point
    ├── GUI/        # Java Swing GUI
    ├── game/       # Game, Swamp, Ogre, Enemy logic
    ├── helper/     # Position, GameObject, SaveLoad serialization
    └── JunitTest/  # GameTest, GUITest, SaveLoadTest, AllTestRun
```

## Running Locally

```bash
mkdir -p bin
javac -d bin src/helper/*.java src/game/*.java src/GUI/*.java src/main/*.java
java -cp bin main.Main
```

To run tests in `src/JunitTest/`, include JUnit 4 on your classpath or open `src/` in an IDE.
