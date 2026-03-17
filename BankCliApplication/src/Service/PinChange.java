package Service;

import Model.User;

import java.util.HashMap;
import java.util.Scanner;

public class PinChange {

    public void pinChange(HashMap<String,User> users, Scanner scan) {

        scan.nextLine();
        System.out.println("Enter your Account Number: ");
        String accountNumber = scan.nextLine();

        User user =  users.get(accountNumber);
        if(!users.containsKey(accountNumber)){
            throw new IllegalArgumentException("Model.User Not Found");
        }

        System.out.println("Enter your Old Pin: ");
        String oldPin = scan.nextLine();

        if(!user.getPin().equals(oldPin)){
            System.out.println("Old Pin is Wrong.");
            System.out.println("Exiting...");
            return;
        }

        System.out.println("Enter your New Pin: ");
        String newPin = scan.nextLine();

        System.out.println("New Pin Set successfully: ");

        user.setPin(newPin);

    }

}
