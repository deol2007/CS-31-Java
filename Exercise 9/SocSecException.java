/**
 * Exception used to signal invalid Social Security Numbers (SSNs).
 * The exception message is constructed as:
 * "Invalid the social security number, " + error
 * where {@code error} describes the specific problem detected.
 */
public class SocSecException extends Exception {
    /**
     * Create a new SocSecException with a detailed error description.
     * @param error a short description of why the SSN is invalid (e.g. "wrong number of characters")
     */
    public SocSecException(String error) {
        // Call superclass constructor with the formatted message expected by the sample output
        super("Invalid the social security number, " + error);
    }
}
