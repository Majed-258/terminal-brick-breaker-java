package brickbreaker;

/** Player-controlled horizontal paddle. */
public final class Paddle {
    private int leftX;
    private final int y;
    private final int length;

    public Paddle() {
        this.length = GameConfig.PADDLE_LENGTH;
        this.y = GameConfig.PADDLE_Y;
        this.leftX = (GameConfig.BOARD_WIDTH - length) / 2;
    }

    public void move(int direction) {
        if (direction == 0) {
            return;
        }
        leftX = GameConfig.clamp(
            leftX + direction,
            GameConfig.minimumPaddleX(),
            GameConfig.maximumPaddleX()
        );
    }

    public boolean contains(int x) {
        return x >= leftX && x < leftX + length;
    }

    public int getCenterX() {
        return leftX + (length / 2);
    }

    public int getLeftX() {
        return leftX;
    }

    public int getRightX() {
        return leftX + length - 1;
    }

    public int getY() {
        return y;
    }

    public int getLength() {
        return length;
    }

    public void reset() {
        leftX = (GameConfig.BOARD_WIDTH - length) / 2;
    }
}
