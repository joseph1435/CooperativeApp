package service;

import model.Member;
import model.Transaction;
import java.io.*;
import java.util.List;

public class FileStorageService {
    private static final String MEMBER_FILE = "members.txt";
    private static final String TRANSACTION_FILE = "transactions.txt";

    // ===== LOAD MEMBERS =====
    public static void loadMembers(List<Member> members) {
        members.clear();
        File file = new File(MEMBER_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                double balance = (data.length >= 4) ? Double.parseDouble(data[3]) : 0.0;
                Member m = new Member(data[0], data[1], data[2], balance);
                members.add(m);
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
    }

    // ===== SAVE MEMBERS =====
    public static void saveMembers(List<Member> members) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(MEMBER_FILE))) {
            for (Member m : members) {
                pw.println(m.getId() + "," + m.getName() + "," + m.getDateJoined() + "," + m.getBalance());
            }
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    // ===== LOAD TRANSACTIONS =====
    public static void loadTransactions(List<Transaction> transactions) {
        transactions.clear();
        File file = new File(TRANSACTION_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 4) {
                    Transaction t = new Transaction(
                            data[0],                // Member ID
                            data[1],                // Type (CONTRIBUTION/WITHDRAWAL)
                            Double.parseDouble(data[2]), // Amount
                            data[3]                 // Date
                    );
                    transactions.add(t);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
    }

    // ===== SAVE TRANSACTIONS =====
    public static void saveTransactions(List<Transaction> transactions) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TRANSACTION_FILE))) {
            for (Transaction t : transactions) {
                pw.println(t.getMemberId() + "," + t.getType() + "," + t.getAmount() + "," + t.getDate());
            }
        } catch (IOException e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }
}
