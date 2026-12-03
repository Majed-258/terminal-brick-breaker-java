package brickbreaker;

/** Coordinates input, simulation, scoring, level changes, and rendering. */
public final class Game {
    private final Renderer renderer;
    private final CommandReader commandReader;
    private final ScoreKeeper scoreKeeper;
    private final Paddle paddle;
    private GameState state;
    private Level level;
    private Board board;
    private Ball ball;
    private int lives;
    private String status;

    public Game() {
        renderer = new Renderer();
        commandReader = new CommandReader();
        scoreKeeper = new ScoreKeeper();
        paddle = new Paddle();
        state = GameState.RUNNING;
        lives = GameConfig.STARTING_LIVES;
        status = "Ready. Use A, D, or S to begin.";
        loadLevel(1);
    }

    public void run() {
        renderer.printTitle();
        renderer.printWelcome();
        while (state == GameState.RUNNING) {
            renderer.render(board, ball, paddle, scoreKeeper, level, lives, status);
            PlayerCommand command = commandReader.readCommand();
            handle(command);
        }
        renderer.render(board, ball, paddle, scoreKeeper, level, lives, status);
        renderer.printEnd(state, scoreKeeper);
    }

    private void handle(PlayerCommand command) {
        if (command.getType() == PlayerCommand.Type.QUIT) {
            state = GameState.QUIT;
            status = "You chose to end the run.";
            return;
        }
        if (command.getType() == PlayerCommand.Type.HELP) {
            renderer.printHelp();
            status = "Choose a paddle move, or type H again for help.";
            return;
        }
        if (command.getType() == PlayerCommand.Type.INVALID) {
            status = command.getMessage();
            return;
        }
        if (command.advancesGame()) {
            advance(command.getPaddleDirection(), command.getFrames());
        }
    }

    private void advance(int direction, int frames) {
        status = "";
        for (int frame = 0; frame < frames && state == GameState.RUNNING; frame++) {
            paddle.move(direction);
            scoreKeeper.recordFrame();
            BallEvent event = ball.advance(board, paddle);
            consume(event);
            if (event.wasLifeLost() || state != GameState.RUNNING) {
                break;
            }
            if (board.isClear()) {
                clearLevel();
                break;
            }
        }
        if (status.length() == 0) {
            status = "Ball moving. Read its position, then choose the next paddle command.";
        }
    }

    private void consume(BallEvent event) {
        if (event.wasBrickDestroyed()) {
            scoreKeeper.recordBrickDestroyed(event.getPointsEarned());
            status = "Brick broken: +" + event.getPointsEarned() + " points.";
        } else if (event.wasBrickHit()) {
            status = "A strong brick was hit; it needs another hit.";
        }
        if (event.wasPaddleHit()) {
            scoreKeeper.recordPaddleHit();
            status = "Paddle hit! The ball bounced back up.";
        }
        if (event.wasLifeLost()) {
            lives--;
            if (lives <= 0) {
                lives = 0;
                state = GameState.GAME_OVER;
                status = "No lives remain.";
            } else {
                ball.serve(level.getNumber());
                status = "Life lost. " + lives + " life/lives remain; the ball is back in play.";
            }
        }
    }

    private void clearLevel() {
        scoreKeeper.recordLevelCleared();
        if (level.getNumber() >= GameConfig.LAST_LEVEL) {
            state = GameState.VICTORY;
            status = "Final level cleared. You win!";
            return;
        }
        int nextLevel = level.getNumber() + 1;
        loadLevel(nextLevel);
        status = "Level cleared! +100 bonus. Now starting level " + nextLevel + ".";
    }

    private void loadLevel(int number) {
        level = Level.forNumber(number);
        board = new Board(level);
        ball = new Ball(number);
        paddle.reset();
    }

    public GameState getState() {
        return state;
    }

    public int getLives() {
        return lives;
    }

    public Level getLevel() {
        return level;
    }

    public Board getBoard() {
        return board;
    }

    public Ball getBall() {
        return ball;
    }

    public Paddle getPaddle() {
        return paddle;
    }

    public ScoreKeeper getScoreKeeper() {
        return scoreKeeper;
    }
}
