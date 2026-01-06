# Walking Board Game

A Java tile-based movement game with JUnit tests.

## Description

A board game framework where a player moves across a tile grid, with each tile having a score value. The project demonstrates test-driven development with comprehensive JUnit test cases for all game mechanics.

## Features

- Tile-based grid movement
- Direction-based navigation (UP, DOWN, LEFT, RIGHT)
- Score tracking per tile
- Position validation
- Comprehensive unit tests

## How It Works

1. Create board with initial tile values
2. Move player in any direction
3. Each move updates position and can modify tile value
4. Track scores and validate movements
5. Handle boundary conditions

## Game Mechanics

- Each tile has a score value (minimum: BASE_TILE_SCORE = 3)
- Moving to a tile returns its current value
- Can update tile values after visiting
- Invalid moves return 0

## Usage

```bash
# Compile
javac -cp ".:junit.jar" *.java enums/*.java tests/*.java

# Run tests
java -cp ".:junit.jar" org.junit.runner.JUnitCore tests.WalkingBoardBasicTestSuite
```

## Files

- `WalkingBoard.java` - Main game board logic
- `WalkingBoardTest.java` - Unit tests
- `enums/Direction.java` - Movement directions enum
- `tests/` - Additional test files
  - `WalkingBoardStructureTest.java`
  - `DirectionStructureTest.java`
  - `WalkingBoardBasicTestSuite.java`
