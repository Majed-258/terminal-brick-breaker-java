package brickbreaker;

/** Parsed player input used by the game loop. */
public final class PlayerCommand {
    public enum Type {
        MOVE_LEFT,
        MOVE_RIGHT,
        WAIT,
        HELP,
        QUIT,
        INVALID
    }

    private final Type type;
    private final int frames;
    private final String message;

    private PlayerCommand(Type type, int frames, String message) {
        this.type = type;
        this.frames = frames;
        this.message = message;
    }

    public static PlayerCommand action(Type type, int frames) {
        return new PlayerCommand(type, frames, "");
    }

    public static PlayerCommand simple(Type type) {
        return new PlayerCommand(type, 0, "");
    }

    public static PlayerCommand invalid(String message) {
        return new PlayerCommand(Type.INVALID, 0, message);
    }

    public Type getType() {
        return type;
    }

    public int getFrames() {
        return frames;
    }

    public String getMessage() {
        return message;
    }

    public int getPaddleDirection() {
        if (type == Type.MOVE_LEFT) {
            return -1;
        }
        if (type == Type.MOVE_RIGHT) {
            return 1;
        }
        return 0;
    }

    public boolean advancesGame() {
        return type == Type.MOVE_LEFT || type == Type.MOVE_RIGHT || type == Type.WAIT;
    }
}
