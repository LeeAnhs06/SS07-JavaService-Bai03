package org.example.ss07javaservicebai03.controller;

import org.example.ss07javaservicebai03.service.FinanceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    private final FinanceService financeService;

    public FinanceController(FinanceService financeService) {
        this.financeService = financeService;
    }

    @GetMapping("/balance")
    public String getBalance() {
        return financeService.getBalance();
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam double amount, @RequestParam(required = false) String otp) {
        return financeService.withdraw(amount, otp);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String toUser,
                           @RequestParam double amount,
                           @RequestParam(required = false) String otp) {
        return financeService.transfer(toUser, amount, otp);
    }
}

