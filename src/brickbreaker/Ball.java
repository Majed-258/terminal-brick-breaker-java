package brickbreaker;

/**
 * Ball position and grid-based collision handling.
 *
 * One command frame advances the ball by one cell. This keeps the rules easy
 * to follow in a text terminal while still allowing users to submit several
 * frames in one command.
 */
public final class Ball {
    private int x;
    private int y;
    private int velocityX;
    private int velocityY;

    public Ball(int levelNumber) {
        serve(levelNumber);
    }

    public void serve(int levelNumber) {
        x = GameConfig.boardCenterX();
        y = GameConfig.PADDLE_Y - 1;
        velocityX = levelNumber % 2 == 0 ? -1 : 1;
        velocityY = -1;
    }

    public BallEvent advance(Board board, Paddle paddle) {
        boolean wallHit = false;
        boolean paddleHit = false;
        boolean brickHit = false;
        boolean brickDestroyed = false;
        int pointsEarned = 0;

        int nextX = x + velocityX;
        int nextY = y + velocityY;

        if (nextX <= 0 || nextX >= GameConfig.BOARD_WIDTH - 1) {
            velocityX = -velocityX;
            nextX = x + velocityX;
            wallHit = true;
        }
        if (nextY <= 0) {
            velocityY = 1;
            nextY = y + velocityY;
            wallHit = true;
        }

        if (board.hasBrickAt(nextX, nextY)) {
            int reward = board.hitAt(nextX, nextY);
            brickHit = reward >= 0;
            if (reward > 0) {
                pointsEarned = reward;
                brickDestroyed = true;
            }
            reflectFromBrick(board, nextX, nextY);
            nextX = x + velocityX;
            nextY = y + velocityY;
            if (board.hasBrickAt(nextX, nextY)) {
                nextX = x;
                nextY = y;
            }
        }

        if (velocityY > 0 && nextY == paddle.getY() && paddle.contains(nextX)) {
            paddleHit = true;
            int impact = nextX - paddle.getCenterX();
            if (impact <= -2) {
                velocityX = -1;
            } else if (impact >= 2) {
                velocityX = 1;
            } else if (velocityX == 0) {
                velocityX = impact < 0 ? -1 : 1;
            }
            velocityY = -1;
            nextY = paddle.getY() - 1;
            nextX = GameConfig.clamp(
                x + velocityX,
                GameConfig.minimumBallX(),
                GameConfig.maximumBallX()
            );
        }

        if (nextY >= GameConfig.floorY()) {
            return new BallEvent(brickHit, brickDestroyed, paddleHit,
                wallHit, true, pointsEarned);
        }

        x = nextX;
        y = nextY;
        return new BallEvent(brickHit, brickDestroyed, paddleHit,
            wallHit, false, pointsEarned);
    }

    private void reflectFromBrick(Board board, int hitX, int hitY) {
        boolean horizontalNeighbor = board.hasBrickAt(hitX, y);
        boolean verticalNeighbor = board.hasBrickAt(x, hitY);
        if (horizontalNeighbor && !verticalNeighbor) {
            velocityX = -velocityX;
        } else {
            velocityY = -velocityY;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getVelocityX() {
        return velocityX;
    }

    public int getVelocityY() {
        return velocityY;
    }

}
