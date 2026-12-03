package brickbreaker;

/** A single breakable cell in the level. */
public final class Brick {
    private final int x;
    private final int y;
    private final int row;
    private final int column;
    private final int maximumDurability;
    private final int points;
    private int durability;
    private boolean destroyed;

    public Brick(int x, int y, int row, int column, int durability, int points) {
        if (durability < 1) {
            throw new IllegalArgumentException("Brick durability must be at least one.");
        }
        this.x = x;
        this.y = y;
        this.row = row;
        this.column = column;
        this.durability = durability;
        this.maximumDurability = durability;
        this.points = points;
        this.destroyed = false;
    }

    /**
     * Applies one ball hit. Returns true only on the hit that breaks the brick.
     */
    public boolean takeHit() {
        if (destroyed) {
            return false;
        }
        durability--;
        if (durability <= 0) {
            durability = 0;
            destroyed = true;
            return true;
        }
        return false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getDurability() {
        return durability;
    }

    public int getMaximumDurability() {
        return maximumDurability;
    }

    public int getPoints() {
        return points;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    /** The map shows damaged strong bricks differently from fresh ones. */
    public char displayCharacter() {
        if (destroyed) {
            return ' ';
        }
        if (maximumDurability > 1 && durability < maximumDurability) {
            return ':';
        }
        if (maximumDurability > 1) {
            return '@';
        }
        return '#';
    }
}
