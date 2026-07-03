//  dint import java.lang.Exception  since It is part of the Java standard library  
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}