package brickbreaker;

/** Small result object describing what happened during one simulation frame. */
public final class BallEvent {
    private final boolean brickHit;
    private final boolean brickDestroyed;
    private final boolean paddleHit;
    private final boolean wallHit;
    private final boolean lostLife;
    private final int pointsEarned;

    public BallEvent(boolean brickHit, boolean brickDestroyed, boolean paddleHit,
                     boolean wallHit, boolean lostLife, int pointsEarned) {
        this.brickHit = brickHit;
        this.brickDestroyed = brickDestroyed;
        this.paddleHit = paddleHit;
        this.wallHit = wallHit;
        this.lostLife = lostLife;
        this.pointsEarned = pointsEarned;
    }

    public boolean wasBrickHit() {
        return brickHit;
    }

    public boolean wasBrickDestroyed() {
        return brickDestroyed;
    }

    public boolean wasPaddleHit() {
        return paddleHit;
    }

    public boolean wasWallHit() {
        return wallHit;
    }

    public boolean wasLifeLost() {
        return lostLife;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }
}
