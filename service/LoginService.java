package service;

import java.util.Scanner;

public class LoginService {
    public static boolean login(Scanner scanner) {
        System.out.println("==== Cooperative Management System Login ====");
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (username.equals("admin") && password.equals("1234")) {
            System.out.println(" Login successful! Welcome " + username);
            return true;
        } else {
            System.out.println("Invalid credentials. Access denied.");
            return false;
        }
    }
}
