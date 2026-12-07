package ascii_art;

/**
 * Handles the "exit" shell command to terminate the interactive loop.
 *
 * @author Yahel, Noa
 */
class ExitCommand implements Command {
    private final Shell shell;

    /**
     * Constructs an ExitCommand bound to the given shell.
     *
     * @param shell the shell to terminate.
     */
    ExitCommand(Shell shell) {
        this.shell = shell;
    }

    /**
     * Signals the shell to stop running.
     *
     * @param args the command tokens.
     */
    @Override
    public void execute(String[] args) {
        shell.stopRunning();
    }
}