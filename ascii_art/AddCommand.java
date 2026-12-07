package ascii_art;

import image_char_matching.SubImgCharMatcher;


/**
 * Handles the "add" shell command to add characters to the active matcher.
 *
 * @author Yahel, Noa
 */
class AddCommand extends CharsetCommand {
    private static final String ERROR_MSG = "Did not add due to incorrect format.";

    private final SubImgCharMatcher matcher;

    /**
     * Constructs an AddCommand bound to the given character matcher.
     *
     * @param matcher the active SubImgCharMatcher.
     */
    AddCommand(SubImgCharMatcher matcher) {
        super(ERROR_MSG);
        this.matcher = matcher;
    }

    @Override
    protected void updateChar(char c) {
        matcher.addChar(c);
    }
}