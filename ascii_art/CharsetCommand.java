package ascii_art;

import java.util.List;

/**
 * Common execution flow for commands that modify the active character set.
 * @author Yahel, Noa
 */
abstract class CharsetCommand implements Command {
    private static final int VALID_ARG_LENGTH = 2;
    private final String errorMessage;

    protected CharsetCommand(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public final void execute(String[] args) throws ShellCommandException {
        if (args.length < VALID_ARG_LENGTH) {
            throw new ShellCommandException(errorMessage);
        }
        try {
            List<Character> chars = CharRangeParser.parse(args[1]);
            for (char c : chars) {
                updateChar(c);
            }
        } catch (IllegalArgumentException e) {
            throw new ShellCommandException(errorMessage);
        }
    }

    /** Applies the specific command to one character. */
    protected abstract void updateChar(char c);
}
