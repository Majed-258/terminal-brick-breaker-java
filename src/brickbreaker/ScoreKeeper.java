package brickbreaker;

/** Tracks score and a few end-of-game statistics for the current run. */
public final class ScoreKeeper {
    private int score;
    private int bricksDestroyed;
    private int paddleHits;
    private int framesPlayed;
    private int levelsCleared;

    public void recordFrame() {
        framesPlayed++;
    }

    public void recordBrickDestroyed(int points) {
        score += points;
        bricksDestroyed++;
    }

    public void recordPaddleHit() {
        paddleHits++;
    }

    public void recordLevelCleared() {
        levelsCleared++;
        score += 100;
    }

    public int getScore() {
        return score;
    }

    public int getBricksDestroyed() {
        return bricksDestroyed;
    }

    public int getPaddleHits() {
        return paddleHits;
    }

    public int getFramesPlayed() {
        return framesPlayed;
    }

    public int getLevelsCleared() {
        return levelsCleared;
    }
}
