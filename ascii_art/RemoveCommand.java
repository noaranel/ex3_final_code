package ascii_art;

import image_char_matching.SubImgCharMatcher;

/**
 * Handles the "remove" shell command to remove characters from the active matcher.
 *
 * @author Yahel, Noa
 */
class RemoveCommand extends CharsetCommand {
    private static final String ERROR_MSG = "Did not remove due to incorrect format.";

    /**
     * Constructs a RemoveCommand bound to the given character matcher.
     *
     * @param matcher the active SubImgCharMatcher.
     */
    RemoveCommand(SubImgCharMatcher matcher) {
        super(ERROR_MSG,matcher);
    }

    @Override
    protected void updateChar(char c) {
        super.getMatcher().removeChar(c);
    }
}