package model;

public class Member {
    private String id;
    private String name;
    private String dateJoined;
    private double balance;

    public Member(String id, String name, String dateJoined, double balance) {
        this.id = id;
        this.name = name;
        this.dateJoined = dateJoined;
        this.balance = balance;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDateJoined() { return dateJoined; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Joined: " + dateJoined + ", Balance: " + balance;
    }
}
