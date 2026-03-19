package com.example.wmstest;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.wmstest.mapper")
public class WmstestApplication {
    public static void main(String[] args) {
        SpringApplication.run(WmstestApplication.class, args);
    }
}
