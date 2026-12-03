package brickbreaker;

import java.util.Scanner;
import java.util.Locale;

/** Reads and validates commands from the terminal. */
public final class CommandReader {
    private final Scanner scanner;

    public CommandReader() {
        scanner = new Scanner(System.in);
    }

    public PlayerCommand readCommand() {
        System.out.print("Command (A/D/S, H, Q): ");
        if (!scanner.hasNextLine()) {
            return PlayerCommand.simple(PlayerCommand.Type.QUIT);
        }
        return parse(scanner.nextLine());
    }

    public PlayerCommand parse(String input) {
        if (input == null) {
            return PlayerCommand.invalid("Command was empty.");
        }
        String trimmed = input.trim().toLowerCase(Locale.ROOT);
        if (trimmed.length() == 0) {
            return PlayerCommand.action(PlayerCommand.Type.WAIT, 1);
        }
        String[] parts = trimmed.split("\\s+");
        if (parts.length > 2) {
            return PlayerCommand.invalid("Use a command followed by an optional frame count.");
        }

        PlayerCommand.Type type = commandType(parts[0]);
        if (type == PlayerCommand.Type.INVALID) {
            return PlayerCommand.invalid("Unknown command: " + parts[0]);
        }
        if (type == PlayerCommand.Type.HELP || type == PlayerCommand.Type.QUIT) {
            if (parts.length > 1) {
                return PlayerCommand.invalid("Help and quit do not take a frame count.");
            }
            return PlayerCommand.simple(type);
        }

        int frames = 1;
        if (parts.length == 2) {
            try {
                frames = Integer.parseInt(parts[1]);
            } catch (NumberFormatException exception) {
                return PlayerCommand.invalid("Frame count must be a whole number.");
            }
            if (frames < 1 || frames > GameConfig.MAX_FRAMES_PER_COMMAND) {
                return PlayerCommand.invalid(
                    "Frame count must be from 1 to " + GameConfig.MAX_FRAMES_PER_COMMAND + "."
                );
            }
        }
        return PlayerCommand.action(type, frames);
    }

    private PlayerCommand.Type commandType(String token) {
        if (token.equals("a") || token.equals("left")) {
            return PlayerCommand.Type.MOVE_LEFT;
        }
        if (token.equals("d") || token.equals("right")) {
            return PlayerCommand.Type.MOVE_RIGHT;
        }
        if (token.equals("s") || token.equals(".") || token.equals("wait")) {
            return PlayerCommand.Type.WAIT;
        }
        if (token.equals("h") || token.equals("help") || token.equals("?")) {
            return PlayerCommand.Type.HELP;
        }
        if (token.equals("q") || token.equals("quit")) {
            return PlayerCommand.Type.QUIT;
        }
        return PlayerCommand.Type.INVALID;
    }
}
