package model;

public class Contribution extends Transaction {

    public Contribution(String memberId, double amount, String date) {
        super(memberId, "CONTRIBUTION", amount, date);
    }
}
