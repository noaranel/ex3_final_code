package ascii_art;

import image_char_matching.SubImgCharMatcher;

import java.util.List;

/**
 * Template method base class for shell commands that modify the active
 * character set. Validates command arguments, parses character ranges via
 * {@link CharRangeParser}, and delegates per-character updates to subclasses.
 *
 * @author Yahel, Noa
 */
abstract class CharsetCommand implements Command {
    private static final int VALID_ARG_LENGTH = 2;
    private static final int TARGET_ARG_INDEX = 1;

    private final String errorMessage;
    private final SubImgCharMatcher matcher;


    /**
     * Constructs a charset command with the error message thrown on invalid input.
     *
     * @param errorMessage the message included in {@link ShellCommandException}
     *                     when argument validation or parsing fails.
     * @param matcher the active SubImgCharMatcher.
     */
    protected CharsetCommand(String errorMessage, SubImgCharMatcher matcher) {
        this.errorMessage = errorMessage;
        this.matcher = matcher;
    }

    /**
     * Validates arguments, parses the character specification, and applies
     * {@link #updateChar(char)} to each resulting character.
     *
     * @param args the tokenized command input.
     * @throws ShellCommandException if arguments are missing or invalid in format/range.
     */
    @Override
    public final void execute(String[] args) throws ShellCommandException {
        if (args == null || args.length < VALID_ARG_LENGTH) {
            throw new ShellCommandException(errorMessage);
        }

        try {
            List<Character> chars = CharRangeParser.parse(args[TARGET_ARG_INDEX]);
            for (char c : chars) {
                updateChar(c);
            }
        } catch (IllegalArgumentException e) {
            throw new ShellCommandException(errorMessage);
        }
    }

    /**
     * Returns the character matcher used by this command.
     *
     * @return the active {@link SubImgCharMatcher}.
     */
    protected SubImgCharMatcher getMatcher() {
        return matcher;
    }

    /**
     * Applies the subclass's character-set operation to a single valid character.
     *
     * @param c the character to process.
     */
    protected abstract void updateChar(char c);
}