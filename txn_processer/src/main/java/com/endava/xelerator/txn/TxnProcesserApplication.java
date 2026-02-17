package com.endava.xelerator.txn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.endava.xelerator")
public class TxnProcesserApplication {

    public static void main(String[] args) {
        SpringApplication.run(TxnProcesserApplication.class, args);
    }
}
