package com.ljh.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.ljh.ai.mapper")
@SpringBootApplication
public class LJHAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(LJHAiApplication.class, args);
    }

}
