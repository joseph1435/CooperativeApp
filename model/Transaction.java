package model;

public class Transaction {
    private String memberId;
    private String type;    // e.g. CONTRIBUTION or WITHDRAWAL
    private double amount;
    private String date;

    public Transaction(String memberId, String type, double amount, String date) {
        this.memberId = memberId;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public String getMemberId() { return memberId; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }

    @Override
    public String toString() {
        return "[" + type + "] Member ID: " + memberId + ", Amount: " + amount + ", Date: " + date;
    }
}
