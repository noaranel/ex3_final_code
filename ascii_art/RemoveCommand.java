package ascii_art;

import image_char_matching.SubImgCharMatcher;

/**
 * Handles the "remove" shell command to remove characters from the active matcher.
 *
 * @author Yahel, Noa
 */
class RemoveCommand extends CharsetCommand {
    private static final String ERROR_MSG = "Did not remove due to incorrect format.";
    private final SubImgCharMatcher matcher;

    /**
     * Constructs a RemoveCommand bound to the given character matcher.
     *
     * @param matcher the active SubImgCharMatcher.
     */
    RemoveCommand(SubImgCharMatcher matcher) {
        super(ERROR_MSG);
        this.matcher = matcher;
    }

    @Override
    protected void updateChar(char c) {
        matcher.removeChar(c);
    }
}