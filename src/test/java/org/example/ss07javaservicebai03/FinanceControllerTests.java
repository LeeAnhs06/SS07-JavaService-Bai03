package org.example.ss07javaservicebai03;

import org.example.ss07javaservicebai03.exception.OtpRequiredException;
import org.example.ss07javaservicebai03.service.FinanceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class FinanceControllerTests {

    @Autowired
    private FinanceService financeService;

    @Test
    void getBalance_shouldWorkWithoutOtp() {
        assertEquals("Số dư hiện tại: 10,000,000 VND", financeService.getBalance());
    }

    @Test
    void withdraw_shouldFailWhenOtpIsMissing() {
        OtpRequiredException exception = assertThrows(OtpRequiredException.class,
                () -> financeService.withdraw(100000, null));

        assertEquals("OTP không được để trống", exception.getMessage());
    }

    @Test
    void withdraw_shouldFailWhenOtpIsBlank() {
        OtpRequiredException exception = assertThrows(OtpRequiredException.class,
                () -> financeService.withdraw(100000, "   "));

        assertEquals("OTP không được để trống", exception.getMessage());
    }

    @Test
    void transfer_shouldWorkWithOtp() {
        assertEquals("Chuyển khoản thành công đến alice: 250000.0",
                financeService.transfer("alice", 250000, "123456"));
    }
}

