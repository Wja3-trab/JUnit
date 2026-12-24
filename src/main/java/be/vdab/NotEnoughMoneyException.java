package be.vdab;

public class NotEnoughMoneyException extends RuntimeException {
    NotEnoughMoneyException(String msg) {
        super(msg);
    }
}
