package ascii_art;

import ascii_output.AsciiOutput;
import ascii_output.ConsoleAsciiOutput;
import image.ImageProcessor;
import image_char_matching.SubImgCharMatcher;

/**
 * Encapsulates mutable ASCII art session state and enforces validation rules
 * before updating resolution or executing conversions.
 *
 * @author Yahel, Noa
 */
class AsciiArtContext {
    private static final int DEFAULT_RESOLUTION = 2;
    private static final String BOUNDARY_ERROR_MSG =
            "Did not change resolution due to exceeding boundaries.";

    private ImageProcessor imageProcessor;
    private final SubImgCharMatcher charMatcher;
    private int resolution;
    private AsciiOutput output;

    /**
     * Constructs a new conversion context with default resolution and console output.
     *
     * @param charMatcher the character matcher managing the active character set.
     */
    AsciiArtContext(SubImgCharMatcher charMatcher) {
        this.charMatcher = charMatcher;
        this.resolution = DEFAULT_RESOLUTION;
        this.output = new ConsoleAsciiOutput();
    }

    /**
     * Sets the image processor for the currently loaded image.
     *
     * @param imageProcessor the processor holding the padded image and brightness cache.
     */
    void setImageProcessor(ImageProcessor imageProcessor) {
        this.imageProcessor = imageProcessor;
    }

    /**
     * Returns the current ASCII art resolution (characters per row).
     *
     * @return the current resolution.
     */
    int getResolution() {
        return resolution;
    }

    /**
     * Updates the resolution if it is within the bounds allowed by the loaded image.
     *
     * @param resolution the candidate resolution to apply.
     * @throws ShellCommandException if the resolution exceeds image boundaries.
     */
    void setResolution(int resolution) throws ShellCommandException {
        if (!imageProcessor.isValidResolution(resolution)) {
            throw new ShellCommandException(BOUNDARY_ERROR_MSG);
        }
        this.resolution = resolution;
    }

    /**
     * Sets the output destination used when rendering generated ASCII art.
     *
     * @param output the output strategy (console or HTML).
     */
    void setOutput(AsciiOutput output) {
        this.output = output;
    }

    /**
     * Checks whether the active character set contains at least the specified count.
     *
     * @param minimumSize the minimum required number of active characters.
     * @return {@code true} if enough characters are available, {@code false} otherwise.
     */
    boolean hasEnoughChars(int minimumSize) {
        return charMatcher.getSortedChars().size() >= minimumSize;
    }

    /**
     * Runs a fresh {@link AsciiArtAlgorithm} instance with the current state
     * and writes the output to the active {@link AsciiOutput}.
     */
    void runAsciiArt() {
        AsciiArtAlgorithm algorithm = new AsciiArtAlgorithm(
                imageProcessor, charMatcher, resolution);
        char[][] result = algorithm.run();
        output.out(result);
    }
}