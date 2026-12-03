package brickbreaker;

/**
 * Shared dimensions and gameplay limits.
 *
 * Keeping the values here prevents the renderer and physics code from quietly
 * disagreeing about where the walls or paddle are located.
 */
public final class GameConfig {
    public static final int BOARD_WIDTH = 45;
    public static final int BOARD_HEIGHT = 22;
    public static final int FIRST_BRICK_ROW = 2;
    public static final int PADDLE_Y = BOARD_HEIGHT - 2;
    public static final int PADDLE_LENGTH = 7;
    public static final int STARTING_LIVES = 3;
    public static final int MAX_FRAMES_PER_COMMAND = 8;
    public static final int LAST_LEVEL = 5;

    private GameConfig() {
        // Constants only.
    }

    public static int boardCenterX() {
        return BOARD_WIDTH / 2;
    }

    public static int boardCenterY() {
        return BOARD_HEIGHT / 2;
    }

    public static int minimumPaddleX() {
        return 1;
    }

    public static int maximumPaddleX() {
        return BOARD_WIDTH - PADDLE_LENGTH - 1;
    }

    public static int minimumBallX() {
        return 1;
    }

    public static int maximumBallX() {
        return BOARD_WIDTH - 2;
    }

    public static int floorY() {
        return BOARD_HEIGHT - 1;
    }

    public static boolean isInsideBoard(int x, int y) {
        return x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT;
    }

    public static int clamp(int value, int minimum, int maximum) {
        if (value < minimum) {
            return minimum;
        }
        if (value > maximum) {
            return maximum;
        }
        return value;
    }
}
