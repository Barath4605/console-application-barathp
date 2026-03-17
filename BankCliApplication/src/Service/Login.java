package Service;

import Model.User;

import java.util.HashMap;
import java.util.Scanner;

public class Login {
    public User login(HashMap<String,User> users, boolean logged, Scanner scan) {
        System.out.println("Enter Account Number");
        String accountNumber = scan.next();
        if(!users.containsKey(accountNumber)) {
            throw new IllegalArgumentException("Account Number does not exist.");
        }

        User user = users.get(accountNumber);
        System.out.println("Enter Password");

        int totalTry = 3;
        while(totalTry != 0 && !logged) {
            String password = scan.next();
            if(!password.equals(user.getPassword())) {
                System.out.println("Passwords do not match");
                totalTry--;
            } else if(password.equals(user.getPassword())) {
                System.out.println("Service.Login Successful");
                logged = true;
            }
        }
        return user;
    }
}
