package service;

import model.Member;
import model.Transaction;
import model.Contribution;
import model.Withdrawal;

import java.util.ArrayList;
import java.util.List;

public class TransactionService {
    private List<Transaction> transactions = new ArrayList<>();
    private MemberService memberService;

    public TransactionService(MemberService memberService) {
        this.memberService = memberService;
        FileStorageService.loadTransactions(transactions);
    }

    // === Add Contribution ===
    public void addContribution(String memberId, double amount, String date) {
        Member member = memberService.findMemberById(memberId);
        if (member == null) {
            System.out.println(" Member not found!");
            return;
        }

        Contribution c = new Contribution(memberId, amount, date);
        transactions.add(c);
        member.setBalance(member.getBalance() + amount);
        memberService.updateMembersFile();
        FileStorageService.saveTransactions(transactions);

        System.out.println(" Contribution of " + amount + " added for Member ID " + memberId);
    }

    // === Make Withdrawal ===
    public void makeWithdrawal(String memberId, double amount, String date) {
        Member member = memberService.findMemberById(memberId);
        if (member == null) {
            System.out.println(" Member not found!");
            return;
        }

        if (amount > member.getBalance()) {
            System.out.println(" Withdrawal failed! Insufficient balance.");
            return;
        }

        Withdrawal w = new Withdrawal(memberId, amount, date);
        transactions.add(w);
        member.setBalance(member.getBalance() - amount);
        memberService.updateMembersFile();
        FileStorageService.saveTransactions(transactions);

        System.out.println("Withdrawal of " + amount + " done for Member ID " + memberId);
    }

    // === Show Member Statement ===
    public void showMemberStatement(String memberId) {
        System.out.println("==== Statement for Member ID: " + memberId + " ====");
        for (Transaction t : transactions) {
            if (t.getMemberId().equalsIgnoreCase(memberId)) {
                System.out.println(t);
            }
        }
    }

    // === Export Member Statement ===
    public void exportMemberStatement(String memberId) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(new java.io.FileWriter(memberId + "_statement.txt"))) {
            pw.println("==== Statement for Member ID: " + memberId + " ====");
            for (Transaction t : transactions) {
                if (t.getMemberId().equalsIgnoreCase(memberId)) {
                    pw.println(t);
                }
            }
            System.out.println("Statement exported to " + memberId + "_statement.txt");
        } catch (Exception e) {
            System.out.println("Error exporting statement: " + e.getMessage());
        }
    }

    // === Financial Totals ===
    public double getTotalContributions() {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("CONTRIBUTION"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getTotalWithdrawals() {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("WITHDRAWAL"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // === Monthly Summary ===
    public void showMonthlySummary(String month) {
        double totalContributions = 0;
        double totalWithdrawals = 0;

        System.out.println("==== Monthly Summary for " + month + " ====");
        for (Transaction t : transactions) {
            if (t.getDate().startsWith(month)) { // e.g., "2025-07"
                System.out.println(t);
                if (t.getType().equalsIgnoreCase("CONTRIBUTION")) {
                    totalContributions += t.getAmount();
                } else if (t.getType().equalsIgnoreCase("WITHDRAWAL")) {
                    totalWithdrawals += t.getAmount();
                }
            }
        }

        System.out.println("Total Contributions: " + totalContributions);
        System.out.println("Total Withdrawals: " + totalWithdrawals);
        System.out.println("Net: " + (totalContributions - totalWithdrawals));
    }
}
