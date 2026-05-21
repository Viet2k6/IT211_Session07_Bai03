package com.example.aopdemo.it211_session07_bai03;

import com.example.aopdemo.it211_session07_bai03.service.FintechService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class It211Session07Bai03Application {

    public static void main(String[] args) {
        SpringApplication.run(It211Session07Bai03Application.class, args);
    }

    @Bean
    public CommandLineRunner run(FintechService service) {
        return args -> {
            System.out.println("1. Xem số dư: " + service.getBalance());
            System.out.println("2. Rút tiền: " + service.withdraw(100, "123456"));
            System.out.println("3. Chuyển khoản: " + service.transfer("UserA", 50, "000000"));
            System.out.println("4. Rút tiền: " + service.withdraw(100, ""));
        };
    }
}
