package com.adish.grahaksensemono;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GrahaksensemonoApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrahaksensemonoApplication.class, args);
    }

}
