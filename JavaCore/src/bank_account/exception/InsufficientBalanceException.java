package bank_account.exception;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String massage) {
        super(massage);
    }
}
