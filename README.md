# Terminal Brick Breaker

A turn-based, ASCII-rendered Brick Breaker game written in pure Java using only the Java standard library.

## Features

- **Pure Java Standard Library**: Zero external dependencies—compiles and runs with any standard JDK.
- **Turn-Based Frame Simulation**: Enter a command to advance the ball and paddle 1 to 8 frames at a time.
- **5 Hand-Crafted Levels**:
  1. **Warm Up**
  2. **Diamond Grid**
  3. **Crossfire**
  4. **Twin Peaks**
  5. **Final Wall**
- **Multi-Hit Bricks**: Strong bricks (`@`) require multiple hits and visually change to `:` once damaged. Levels 4 and 5 also reinforce select bricks with extra durability.
- **Run Statistics**: Tracks final score, bricks destroyed, paddle hits, levels cleared, and total frames played.

## Requirements

- Java Development Kit (JDK) with `javac` and `java` available on your `PATH`.

## How to Build and Run

From the project root directory (`BrickBreaker game`):

### Compile

```bash
javac -d out src/brickbreaker/*.java
```

### Run

```bash
java -cp out brickbreaker.Main
```

## Controls

Commands are case-insensitive. Movement and wait commands accept an optional frame count from `1` to `8` (default is `1`).

| Command | Alias(es) | Action |
| --- | --- | --- |
| `A` | `LEFT` | Move paddle left |
| `D` | `RIGHT` | Move paddle right |
| `S` | `WAIT`, `.`, *(blank line)* | Keep paddle still |
| `H` | `HELP`, `?` | Display help and controls |
| `Q` | `QUIT` | End the current run |

### Multi-Frame Examples

- `a 4` — Move the paddle left over 4 consecutive frames.
- `d 2` — Move the paddle right over 2 consecutive frames.
- `s 3` — Hold position while the ball advances 3 frames.

> **Note:** Multi-frame commands automatically stop early if you lose a life or clear the current level.

## Board Legend & Gameplay Rules

- **`O`** — Ball
- **`=`** — Paddle (7 cells wide)
- **`#`** — One-hit brick
- **`@`** — Strong brick (2+ hits)
- **`:`** — Damaged strong brick
- **`+`, `-`, `|`** — Arena borders (45×22 grid)

### Lives & Scoring

- You start with **3 lives** (`<3 <3 <3`). Letting the ball reach the bottom floor costs one life and re-serves the ball if lives remain.
- **Paddle Angle**: Hitting the ball near the left or right edge of the paddle directs its horizontal velocity toward that side.
- **Brick Points**: Each destroyed brick awards `(10 × level) + (row × 2) + ((maxDurability - 1) × 5)` points.
- **Level Bonus**: Clearing all bricks in a level awards a **+100** point bonus. Clearing Level 5 wins the game.

## Project Structure

```text
BrickBreaker game/
└── src/
    └── brickbreaker/
        ├── Ball.java           # Ball position, movement, and collision physics
        ├── BallEvent.java      # Per-frame simulation outcome flags
        ├── Board.java          # Brick grid and coordinate mapping
        ├── Brick.java          # Brick durability, scoring, and display glyph
        ├── CommandReader.java  # Terminal input parsing and validation
        ├── Game.java           # Main game loop and state management
        ├── GameConfig.java     # Shared board dimensions and gameplay constants
        ├── GameState.java      # Game loop states (RUNNING, GAME_OVER, VICTORY, QUIT)
        ├── Level.java          # Level formations, names, and durability/point rules
        ├── Main.java           # Application entry point
        ├── Paddle.java         # Paddle state and bounded movement
        ├── PlayerCommand.java  # Parsed command representation
        ├── Renderer.java       # ASCII title, HUD, board, help, and summary output
        └── ScoreKeeper.java    # Score and end-of-run statistics
```
