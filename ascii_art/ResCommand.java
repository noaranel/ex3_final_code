package ascii_art;

/**
 * Handles the "res" shell command for querying or updating the ASCII art resolution.
 *
 * @author Yahel, Noa
 */
class ResCommand implements Command {
    private static final String UP_ARG = "up";
    private static final String DOWN_ARG = "down";
    private static final int SCALE_FACTOR = 2;
    private static final String SET_MSG_PREFIX = "Resolution set to ";
    private static final String SET_MSG_SUFFIX = ".";
    private static final String FORMAT_ERROR_MSG =
            "Did not change resolution due to incorrect format.";

    private final AsciiArtContext context;

    /**
     * Constructs a ResCommand bound to the given context.
     *
     * @param context the context managing the current resolution and image processor.
     */
    ResCommand(AsciiArtContext context) {
        this.context = context;
    }

    /**
     * Prints the current resolution if called with no arguments, or scales it
     * up/down by a factor of 2 within the padded image boundaries.
     *
     * @param args the command tokens.
     * @throws ShellCommandException if the format is invalid or boundaries are exceeded.
     */
    @Override
    public void execute(String[] args) throws ShellCommandException {
        if (args.length == 1) {
            System.out.println(SET_MSG_PREFIX + context.getResolution() + SET_MSG_SUFFIX);
            return;
        }

        int currentRes = context.getResolution();
        int newRes;

        if (args[1].equals(UP_ARG)) {
            newRes = currentRes * SCALE_FACTOR;
        } else if (args[1].equals(DOWN_ARG)) {
            newRes = currentRes / SCALE_FACTOR;
        } else {
            throw new ShellCommandException(FORMAT_ERROR_MSG);
        }

        context.setResolution(newRes);
        System.out.println(SET_MSG_PREFIX + newRes + SET_MSG_SUFFIX);
    }
}