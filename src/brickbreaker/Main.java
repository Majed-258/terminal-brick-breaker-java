package brickbreaker;

/**
 * Entry point for the terminal Brick Breaker game.
 *
 * The program intentionally uses only the Java standard library. Keeping the
 * entry point small makes it easy to launch from an IDE or from a terminal.
 */
public final class Main {
    private Main() {
        // Utility class; there is no reason to create a Main object.
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }
}
