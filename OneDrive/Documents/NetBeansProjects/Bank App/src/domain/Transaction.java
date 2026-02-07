package domain;

import java.time.LocalDateTime;

public class Transaction {
    
    private String accountNumber;
    private String id;
    private Type type;
    private Double amount;
    private LocalDateTime timestamp;
    private String note;

    public Transaction(String accountNumber, String id, Type type, Double amount, LocalDateTime timestamp, String note) {
        this.accountNumber = accountNumber;
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.note = note;
    }
    
}
