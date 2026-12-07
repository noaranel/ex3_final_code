package ascii_art;

import ascii_output.AsciiOutput;
import ascii_output.ConsoleAsciiOutput;
import image.ImageProcessor;
import image_char_matching.SubImgCharMatcher;

/**
 * Holds the current conversion settings and validates changes to them.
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

    AsciiArtContext(SubImgCharMatcher charMatcher) {
        this.charMatcher = charMatcher;
        this.resolution = DEFAULT_RESOLUTION;
        this.output = new ConsoleAsciiOutput();
    }

    void setImageProcessor(ImageProcessor imageProcessor) {
        this.imageProcessor = imageProcessor;
    }

    int getResolution() {
        return resolution;
    }

    void setResolution(int resolution) throws ShellCommandException {
        if (!imageProcessor.isValidResolution(resolution)) {
            throw new ShellCommandException(BOUNDARY_ERROR_MSG);
        }
        this.resolution = resolution;
    }

    void setOutput(AsciiOutput output) {
        this.output = output;
    }

    boolean hasEnoughChars(int minimumSize) {
        return charMatcher.getSortedChars().size() >= minimumSize;
    }

    /** Runs a new algorithm instance using the current settings and output. */
    void runAsciiArt() {
        AsciiArtAlgorithm algorithm = new AsciiArtAlgorithm(
                imageProcessor, charMatcher, resolution);
        char[][] result = algorithm.run();
        output.out(result);
    }
}
