package m6.hm.first;

public class InvalidPaymentDataException extends Exception {
    public InvalidPaymentDataException(String message) {
        super(message);
    }
}