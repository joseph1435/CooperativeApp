package ui;

import service.LoginService;
import service.MemberService;
import service.TransactionService;

import java.util.Scanner;

public class MainApp {
    private static Scanner scanner = new Scanner(System.in);
    private static MemberService memberService = new MemberService();
    private static TransactionService transactionService = new TransactionService(memberService);

    public static void main(String[] args) {
        // Login
        if (!LoginService.login(scanner)) {
            return;
        }

        String choice;
        while (true) {
            System.out.println("\n==== Cooperative Management System ====");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Add Contribution");
            System.out.println("4. Make Withdrawal");
            System.out.println("5. View Member Statement");
            System.out.println("6. Financial Report");
            System.out.println("7. Exit");
            System.out.println("8. Monthly Summary Report");
            System.out.print("Choose option: ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addNewMember();
                    break;
                case "2":
                    memberService.viewAllMembers();
                    break;
                case "3":
                    addContribution();
                    break;
                case "4":
                    makeWithdrawal();
                    break;
                case "5":
                    viewStatement();
                    break;
                case "6":
                    viewFinancialReport();
                    break;
                case "8":
                    viewMonthlySummary();
                    break;
                case "7":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("❌ Invalid option! Try again.");
            }
        }
    }

    private static void addNewMember() {
        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Date Joined (YYYY-MM-DD): ");
        String dateJoined = scanner.nextLine();
        memberService.addMember(name, dateJoined);
    }

    private static void addContribution() {
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        transactionService.addContribution(id, amount, date);
    }

    private static void makeWithdrawal() {
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        transactionService.makeWithdrawal(id, amount, date);
    }

    private static void viewStatement() {
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        transactionService.showMemberStatement(id);
        transactionService.exportMemberStatement(id);
    }

    private static void viewFinancialReport() {
        double totalContributions = transactionService.getTotalContributions();
        double totalWithdrawals = transactionService.getTotalWithdrawals();
        double net = totalContributions - totalWithdrawals;
        System.out.println("==== Financial Report ====");
        System.out.println("Total Contributions: " + totalContributions);
        System.out.println("Total Withdrawals: " + totalWithdrawals);
        System.out.println("Net Balance: " + net);
    }

    private static void viewMonthlySummary() {
        System.out.print("Enter month (e.g. 2025-07): ");
        String month = scanner.nextLine();
        transactionService.showMonthlySummary(month);
    }
}
