import java.time.LocalDateTime;

public class Transaction {
    private LocalDateTime localDateTime;
    private String type;
    private double amount;
    private String details;
    public Transaction(String type, double amount, String detail) {
        this.localDateTime=LocalDateTime.now();
        this.type=type;
        this.amount=amount;
        this.details=details;
    }
    public String toString() {
        return "["+ localDateTime +"]" + type + " - $" + amount + " (" + details + ")";
    }
}
