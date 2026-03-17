import Model.User;
import Service.DatabaseHelper;
import Service.Login;
import Service.PinChange;
import Service.SignUp;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        DatabaseHelper.createTable();
        HashMap<String, User> users = DatabaseHelper.loadUsers();

        System.out.println("Welcome to the user interface");
        System.out.println("Select an Option:");
        System.out.println("==================");
        System.out.println("1. CREATE ACCOUNT");
        System.out.println("2. LOG IN");
        System.out.println("==================");

        Scanner scan = new Scanner(System.in);
        int opt = scan.nextInt();

        User user = new User();

        boolean logged = false;
        while(!logged) {
            if(opt == 1) {
                try {
                    SignUp signUp = new SignUp();
                    user = signUp.signUp(users, logged, scan);
                    logged = true;
                } catch (IllegalArgumentException exception) {
                    System.out.println("=====ERROR=====");
                    System.out.println(exception.getMessage());
                    System.out.println("===============");
                }
            } else if (opt == 2) {
                try {
                    Login log = new Login();
                    user = log.login(users, logged, scan);
                    logged = true;
                } catch (IllegalArgumentException exception) {
                    System.out.println("=====ERROR=====");
                    System.out.println(exception.getMessage());
                    System.out.println("===============");
                }
            } else {
                System.out.println("Invalid Option");
                System.out.println("Select between 1 and 2");
                opt = scan.nextInt();
            }
        }

        while (logged) {

            System.out.println("============");
            System.out.print("1. Deposit | ");
            System.out.print("2. Withdraw | ");
            System.out.print("3. Check Balance | ");
            System.out.print("4. Change Pin | ");
            System.out.println("5. Exit |");
            System.out.println("============");

            opt = scan.nextInt();

            if(opt == 5) {
                System.out.println("Exiting...");
                scan.close();
                logged = false;
            } else if(opt == 1) {
                System.out.println("Enter Amount to Deposit:");
                double amount = scan.nextInt();

                user.deposit(amount);

                System.out.println("Deposited Successfully!");
                DatabaseHelper.updateBalance(user);

                System.out.println("Balance: " + user.getBalance());
            } else if(opt == 2) {
                System.out.println("Enter Amount to Withdraw:");
                double amount = scan.nextInt();

                user.withdraw(amount);

                System.out.println("Withdrawn Successfully!");
                DatabaseHelper.updateBalance(user);

                System.out.println("Balance: " + user.getBalance());
            } else if(opt == 3) {
                System.out.println("Balance: " + user.getBalance());
            } else if(opt == 4) {
                PinChange pin = new PinChange();
                pin.pinChange(users, scan);
            }
            else {
                System.out.println("Invalid Option");
            }
        }
    }
}