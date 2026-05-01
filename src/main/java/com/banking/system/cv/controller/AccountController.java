package com.banking.system.cv.controller;

import com.banking.system.cv.dto.ApiResponse;
import com.banking.system.cv.dto.TransferRequest;
import com.banking.system.cv.model.Account;
import com.banking.system.cv.model.Transaction;
import com.banking.system.cv.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/account")
public class AccountController {

    @Autowired
    private AccountService service;

        @PostMapping("/create")
        public Account create(@RequestParam String name,
                              @RequestParam double balance) {
            return service.createAccount(name, balance);
        }

        @PostMapping("/deposit")
        public ApiResponse deposit(@RequestParam String accNo,
                                   @RequestParam double amount) {
            return service.deposit(accNo, amount);
        }

        @PostMapping("/withdraw")
        public ApiResponse withdraw(@RequestParam String accNo,
                               @RequestParam double amount) {
            return service.withdraw(accNo, amount);
        }

        @PostMapping("/transfer")
        public ApiResponse transfer(@RequestBody TransferRequest req) {
            return service.transfer(req.getFromAcc(), req.getTooAcc(), req.getAmount());
        }

        @GetMapping("/{accNo}")
        public ApiResponse get(@PathVariable String accNo) {
            return service.getAccount(accNo);
        }

        @GetMapping("/statement/{accNo}")
        public List<Transaction> statement(@PathVariable String accNo) {
            return service.getStatement(accNo);
        }
}
