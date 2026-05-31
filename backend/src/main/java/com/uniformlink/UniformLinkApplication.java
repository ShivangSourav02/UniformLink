package com.uniformlink;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.uniformlink")
public class UniformLinkApplication {

    public static void main(String[] args) {
        SpringApplication.run(UniformLinkApplication.class, args);
    }
}
