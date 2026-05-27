package bank_account.exception;

public class InvalidAmountException extends RuntimeException{
    public InvalidAmountException(String massage){
        super(massage);
    }
}
