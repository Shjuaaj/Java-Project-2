package assignment2.exceptions;

public class MalformedCsvException extends DataLoadException {
    public MalformedCsvException(String message) {
        super(message);
    }

    public MalformedCsvException(String message, Throwable cause) {
        super(message, cause);
    }
}
