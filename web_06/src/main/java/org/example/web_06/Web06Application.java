package org.example.web_06;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.web_06") // 告诉 SpringBoot 去哪里扫描你的 Mapper 接口
public class Web06Application {

    public static void main(String[] args) {
        SpringApplication.run(Web06Application.class, args);
    }
}