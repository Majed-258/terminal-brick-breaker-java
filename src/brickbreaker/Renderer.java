package brickbreaker;

/** Draws the game board and text menus using plain ASCII characters. */
public final class Renderer {
    public void printTitle() {
        System.out.println();
        System.out.println("  ____       _      _    ____  ____  ____  ____  ____  ____  ____");
        System.out.println(" | __ ) _ __(_) ___| | _| __ )|  _ \\| __ )|  _ \\| __ )| __ )");
        System.out.println(" |  _ \\| '__| |/ __| |/ /  _ \\| |_) |  _ \\| |_) |  _ \\|  _ \\ ");
        System.out.println(" | |_) | |  | | (__|   <| |_) |  _ <| |_) |  _ <| |_) | |_) |");
        System.out.println(" |____/|_|  |_|\\___|_|\\_\\____/|_| \\_\\____/|_| \\_\\____/|____/");
        System.out.println("                 TERMINAL BRICK BREAKER");
        System.out.println("---------------------------------------------------------------");
    }

    public void printWelcome() {
        System.out.println("Break every brick, keep the ball above the floor, and clear five levels.");
        System.out.println("The game is turn-based: enter a command to advance the ball.");
        System.out.println("Type H for controls. A blank line waits for one frame.");
        System.out.println();
    }

    public void render(Board board, Ball ball, Paddle paddle, ScoreKeeper score,
                       Level level, int lives, String status) {
        printHud(board, score, level, lives, status);
        printTopBorder();
        for (int y = 0; y < GameConfig.BOARD_HEIGHT; y++) {
            StringBuilder line = new StringBuilder(GameConfig.BOARD_WIDTH + 2);
            line.append('|');
            for (int x = 1; x < GameConfig.BOARD_WIDTH - 1; x++) {
                line.append(characterAt(x, y, board, ball, paddle));
            }
            line.append('|');
            System.out.println(line.toString());
        }
        printBottomBorder();
    }

    private void printHud(Board board, ScoreKeeper score, Level level, int lives,
                          String status) {
        System.out.println();
        System.out.println("LEVEL " + level.getNumber() + " - " + level.getName()
            + "    SCORE " + score.getScore() + "    LIVES " + hearts(lives));
        System.out.println("Bricks left: " + board.getRemainingBricks()
            + "    Bricks broken: " + score.getBricksDestroyed());
        if (status != null && status.length() > 0) {
            System.out.println(status);
        }
    }

    private char characterAt(int x, int y, Board board, Ball ball, Paddle paddle) {
        if (ball.getX() == x && ball.getY() == y) {
            return 'O';
        }
        if (y == paddle.getY() && paddle.contains(x)) {
            return '=';
        }
        char brick = board.displayAt(x, y);
        if (brick != ' ') {
            return brick;
        }
        return ' ';
    }

    private String hearts(int lives) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < lives; i++) {
            result.append("<3 ");
        }
        if (lives == 0) {
            result.append("none");
        }
        return result.toString().trim();
    }

    private void printTopBorder() {
        StringBuilder line = new StringBuilder();
        line.append('+');
        for (int x = 0; x < GameConfig.BOARD_WIDTH - 2; x++) {
            line.append('-');
        }
        line.append('+');
        System.out.println(line.toString());
    }

    private void printBottomBorder() {
        printTopBorder();
        System.out.println("O = ball   # = one-hit brick   @ = strong brick   : = damaged brick");
        System.out.println("= = paddle");
    }

    public void printHelp() {
        System.out.println();
        System.out.println("CONTROLS");
        System.out.println("  A or LEFT       move the paddle left");
        System.out.println("  D or RIGHT      move the paddle right");
        System.out.println("  S, WAIT or .    keep the paddle still");
        System.out.println("  H, HELP or ?    show these controls");
        System.out.println("  Q or QUIT       end the current run");
        System.out.println();
        System.out.println("Add a frame count to move/advance several turns, up to 8:");
        System.out.println("  a 4             move left over four frames");
        System.out.println("  s 3             hold position while the ball moves three frames");
        System.out.println();
        System.out.println("Aim for the ball's path. The paddle edge sends it sideways.");
        System.out.println("A hit on an @ brick needs two hits; : shows a damaged strong brick.");
    }

    public void printEnd(GameState state, ScoreKeeper score) {
        System.out.println();
        if (state == GameState.VICTORY) {
            System.out.println("YOU CLEARED ALL FIVE LEVELS! YOU WIN!");
        } else if (state == GameState.GAME_OVER) {
            System.out.println("GAME OVER - the ball fell off the board.");
        } else {
            System.out.println("Run ended. Thanks for playing!");
        }
        System.out.println("Final score: " + score.getScore());
        System.out.println("Bricks destroyed: " + score.getBricksDestroyed());
        System.out.println("Paddle hits: " + score.getPaddleHits());
        System.out.println("Levels cleared: " + score.getLevelsCleared());
        System.out.println("Frames played: " + score.getFramesPlayed());
    }
}
