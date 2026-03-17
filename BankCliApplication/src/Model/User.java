package Model;

import org.jetbrains.annotations.NotNull;

public class User {

    private String username;
    private String accountNumber;
    private String email;
    private String password;
    private String phoneNumber;
    private String pin;
    private double balance;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if(amount < 100){
            throw new IllegalArgumentException("Amount must be of at least 100");
        }

        if(amount % 100 != 0) {
            throw new IllegalArgumentException("Amount must be a multiple of 100");
        }

        if(amount > balance){
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance -= amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        if(!accountNumber.matches("\\d{16}")){
            throw new IllegalArgumentException("Account number length must be 16 digits long.");
        }
        this.accountNumber = accountNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        String pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if(!email.matches(pattern)) {
            throw new  IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if(password.length() < 8) {
            throw new IllegalArgumentException("Password length must be at least 8 characters.");
        }
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@NotNull String phoneNumber) {
        if(!phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number length must be 10 digits.");
        }
        this.phoneNumber = phoneNumber;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(@NotNull String pin) {
        if(!pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Pin must be 4 digits long.");
        }
        this.pin = pin;
    }
}
