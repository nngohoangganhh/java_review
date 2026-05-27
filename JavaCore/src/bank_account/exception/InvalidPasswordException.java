package bank_account.exception;

public class InvalidPasswordException extends RuntimeException{
    public InvalidPasswordException(String massage){
        super(massage);
    }

}
