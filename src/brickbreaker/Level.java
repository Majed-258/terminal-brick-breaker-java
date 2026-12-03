package brickbreaker;

import java.util.Arrays;

/**
 * Holds one of the hand-designed brick formations.
 *
 * A hash is a one-hit brick, an at sign is a two-hit brick, and a dot is an
 * empty cell. Later levels add a few extra hits to some bricks to increase the
 * challenge without changing the shape of the formation.
 */
public final class Level {
    private static final String[][] FORMATIONS = {
        {
            "#####################",
            "#####################",
            "#####################",
            "#####################"
        },
        {
            "..@@@@@@@@@@@@@@@@@..",
            ".###################.",
            "#####################",
            ".###################.",
            "..@@@@@@@@@@@@@@@@@.."
        },
        {
            "###...#########...###",
            ".###.###########.###.",
            "..#################..",
            ".###.###########.###.",
            "###...#########...###"
        },
        {
            "@@@@@.....#####.....@@@@@",
            ".###.#####...#####.###.",
            "..###.###########.###..",
            "...#################...",
            "....@@@@@@@@@@@@@...."
        },
        {
            "@#@#@#@#@#@#@#@#@#@#@",
            "#####################",
            "..@@@@@@@@@@@@@@@@@..",
            "#####################",
            "@#@#@#@#@#@#@#@#@#@#@",
            "....#########...."
        }
    };

    private final int number;
    private final String[] rows;

    private Level(int number, String[] rows) {
        this.number = number;
        this.rows = rows;
    }

    public static Level forNumber(int levelNumber) {
        if (levelNumber < 1 || levelNumber > GameConfig.LAST_LEVEL) {
            throw new IllegalArgumentException("Level number is outside the game.");
        }
        String[] source = FORMATIONS[levelNumber - 1];
        return new Level(levelNumber, Arrays.copyOf(source, source.length));
    }

    public int getNumber() {
        return number;
    }

    public int getRowCount() {
        return rows.length;
    }

    public String getRow(int row) {
        return rows[row];
    }

    public int getWidth() {
        int width = 0;
        for (String row : rows) {
            if (row.length() > width) {
                width = row.length();
            }
        }
        return width;
    }

    public int getLeftOffset() {
        return (GameConfig.BOARD_WIDTH - getWidth()) / 2;
    }

    public int durabilityFor(char symbol, int row, int column) {
        int durability = symbol == '@' ? 2 : 1;
        if (number >= 4 && symbol != '.' && (row + column + number) % 11 == 0) {
            durability++;
        }
        return durability;
    }

    public int pointsFor(int row, int durability) {
        return (10 * number) + (row * 2) + ((durability - 1) * 5);
    }

    public String getName() {
        String[] names = {
            "Warm Up",
            "Diamond Grid",
            "Crossfire",
            "Twin Peaks",
            "Final Wall"
        };
        return names[number - 1];
    }
}
