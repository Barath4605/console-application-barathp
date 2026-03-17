package Service;

import Model.User;

import java.util.HashMap;
import java.util.Scanner;

public class SignUp {

    public User signUp(HashMap<String,User> users, boolean logged, Scanner scan) {
        User user = new User();
        System.out.println("Enter your name");
        String name =  scan.next();
        user.setUsername(name);

        System.out.println("Enter your Account Number");
        String accountNumber =  scan.next();
        user.setAccountNumber(accountNumber);

        if(users.containsKey(accountNumber)) {
            throw new IllegalArgumentException("Account number already exists.");
        }

        System.out.println("Enter your Email");
        String email = scan.next();
        user.setEmail(email);

        System.out.println("Enter your Password");
        String password = scan.next();
        user.setPassword(password);

        boolean confirmPassword = false;
        while(!confirmPassword) {
            System.out.println("Enter your Password Again");
            String passwordAgain = scan.next();
            if(password.equals(passwordAgain)) {
                confirmPassword = true;
            } else {
                System.out.println("Passwords do not match");
            }
        }

        System.out.println("Phone Number");
        String phoneNumber = scan.next();
        user.setPhoneNumber(phoneNumber);

        System.out.println("Set Account Pin");
        String pin = scan.next();
        user.setPin(pin);

        users.put(user.getAccountNumber(), user);
        DatabaseHelper.saveUser(user);

        System.out.println("Sign Up Successful!");
        logged = true;

        return user;

    }
}
