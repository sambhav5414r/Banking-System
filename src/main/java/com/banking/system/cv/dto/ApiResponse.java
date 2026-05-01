package com.banking.system.cv.dto;

public class ApiResponse {

    private String message;
    private String accountNumber;
    private double balance;

    public ApiResponse() {}

    public ApiResponse(String message, String accountNumber, double balance) {
        this.message = message;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
