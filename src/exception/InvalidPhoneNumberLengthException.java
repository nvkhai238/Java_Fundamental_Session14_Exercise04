package exception;

// Custom exception ke thua tu Exception (checked exception)
public class InvalidPhoneNumberLengthException extends Exception {
    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }
}