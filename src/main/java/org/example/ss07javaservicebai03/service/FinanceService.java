package org.example.ss07javaservicebai03.service;

import org.example.ss07javaservicebai03.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class FinanceService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công đến " + toUser + ": " + amount;
    }

    public String getBalance() {
        return "Số dư hiện tại: 10,000,000 VND";
    }
}

