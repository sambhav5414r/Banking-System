package com.banking.system.cv.dto;

public class TransferRequest{
    private String fromAcc;
    private String tooAcc;
    private double amount;

    public TransferRequest() { }

    public TransferRequest(String fromAcc, String tooAcc, double amount) {
        this.fromAcc = fromAcc;
        this.tooAcc = tooAcc;
        this.amount = amount;
    }

    public String getFromAcc() {
        return fromAcc;
    }

    public void setFromAcc(String fromAcc) {
        this.fromAcc = fromAcc;
    }

    public String getTooAcc() {
        return tooAcc;
    }

    public void setTooAcc(String tooAcc) {
        this.tooAcc = tooAcc;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
