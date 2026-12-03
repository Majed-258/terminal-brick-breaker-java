package brickbreaker;

/** The board owns the brick cells and translates screen coordinates to them. */
public final class Board {
    private final Brick[][] bricks;
    private final int leftOffset;
    private final int rowCount;
    private int remainingBricks;

    public Board(Level level) {
        rowCount = level.getRowCount();
        leftOffset = level.getLeftOffset();
        bricks = new Brick[rowCount][level.getWidth()];
        remainingBricks = 0;

        for (int row = 0; row < rowCount; row++) {
            String pattern = level.getRow(row);
            for (int column = 0; column < pattern.length(); column++) {
                char symbol = pattern.charAt(column);
                if (symbol == '.') {
                    continue;
                }
                int durability = level.durabilityFor(symbol, row, column);
                int boardX = leftOffset + column;
                int boardY = GameConfig.FIRST_BRICK_ROW + row;
                int points = level.pointsFor(row, durability);
                bricks[row][column] = new Brick(
                    boardX, boardY, row, column, durability, points
                );
                remainingBricks++;
            }
        }
    }

    public Brick getBrickAt(int x, int y) {
        int row = y - GameConfig.FIRST_BRICK_ROW;
        int column = x - leftOffset;
        if (row < 0 || row >= rowCount || column < 0 || column >= bricks[row].length) {
            return null;
        }
        return bricks[row][column];
    }

    public boolean hasBrickAt(int x, int y) {
        Brick brick = getBrickAt(x, y);
        return brick != null && !brick.isDestroyed();
    }

    /**
     * Damages the brick at a coordinate.
     * Returns -1 for no brick, 0 for a surviving brick, or its points when it
     * has just been destroyed.
     */
    public int hitAt(int x, int y) {
        Brick brick = getBrickAt(x, y);
        if (brick == null || brick.isDestroyed()) {
            return -1;
        }
        boolean destroyed = brick.takeHit();
        if (!destroyed) {
            return 0;
        }
        remainingBricks--;
        return brick.getPoints();
    }

    public char displayAt(int x, int y) {
        Brick brick = getBrickAt(x, y);
        if (brick == null || brick.isDestroyed()) {
            return ' ';
        }
        return brick.displayCharacter();
    }

    public int getRemainingBricks() {
        return remainingBricks;
    }

    public boolean isClear() {
        return remainingBricks == 0;
    }

    public int getBrickRowCount() {
        return rowCount;
    }

    public int getLeftOffset() {
        return leftOffset;
    }

    public int getBrickColumnCount() {
        return bricks.length == 0 ? 0 : bricks[0].length;
    }
}
