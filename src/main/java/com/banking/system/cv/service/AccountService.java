package com.banking.system.cv.service;

import com.banking.system.cv.dto.ApiResponse;
import com.banking.system.cv.model.Account;
import com.banking.system.cv.model.Transaction;
import com.banking.system.cv.repository.AccountRepository;
import com.banking.system.cv.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Account createAccount(String name, double balance){
        String accNo = generateAccountNumber();

        Account acc = new Account();
        acc.setAccountNumber(accNo);
        acc.setName(name);
        acc.setBalance(balance);

        return accountRepository.save(acc);
    }

    public ApiResponse deposit(String accNo, double amount){
        Account acc = accountRepository.findById(accNo).orElseThrow(() -> new RuntimeException("Account Not Found"));

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        acc.setBalance(acc.getBalance() + amount);
        accountRepository.save(acc);

        saveTransaction(accNo, "deposit", amount);

        return new ApiResponse(
                "Deposit successful",
                accNo,
                acc.getBalance()
        );
    }

    public ApiResponse withdraw(String accNo, double amount) {

        Account acc = accountRepository.findById(accNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (amount <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        accountRepository.save(acc);

        saveTransaction(accNo, "withdraw", amount);

        return new ApiResponse(
                "Withdraw successful",
                accNo,
                acc.getBalance()
        );
    }

    @Transactional
    public ApiResponse transfer(String fromAcc, String toAcc, double amount) {

        Account sender = accountRepository.findById(fromAcc)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account receiver = accountRepository.findById(toAcc)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (amount <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        saveTransaction(fromAcc, "transfer-debit", amount);
        saveTransaction(toAcc, "transfer-credit", amount);

        return new ApiResponse(
                "Transfer successful",
                fromAcc + " -> " + toAcc,
                sender.getBalance()
        );
    }

    public ApiResponse getAccount(String accNo) {

        Account acc = accountRepository.findById(accNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return new ApiResponse(
                "Account fetched successfully",
                accNo,
                acc.getBalance()
        );
    }

    public List<Transaction> getStatement(String accNo) {
        return transactionRepository.findByAccountNumber(accNo);
    }

    private void saveTransaction(String accNo, String type, double amount){
        Transaction tx = new Transaction();

        tx.setAccountNumber(accNo);
        tx.setType(type);
        tx.setAmount(amount);
        tx.setDate(LocalDate.now());

        transactionRepository.save(tx);
    }

    private String generateAccountNumber() {
        return String.valueOf((long)(Math.random() * 9000000000L) + 1000000000L);
    }
    }
