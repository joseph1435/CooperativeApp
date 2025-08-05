package model;

public class Withdrawal extends Transaction {

    public Withdrawal(String memberId, double amount, String date) {
        super(memberId, "WITHDRAWAL", amount, date);
    }
}
