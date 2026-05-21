package com.example.aopdemo.it211_session07_bai03.service;

import com.example.aopdemo.it211_session07_bai03.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class FintechService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công: " + amount + " VNĐ";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công " + amount + " VNĐ tới " + toUser;
    }

    public String getBalance() {
        return "Số dư hiện tại: 1,000,000 VNĐ";
    }
}
