
package com.enterprise.itsm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ItsmApplication {

    public static void main(String[] args) {

        SpringApplication.run(ItsmApplication.class, args);

        System.out.println("====================================");
        System.out.println(" ENTERPRISE ITSM SYSTEM STARTED");
        System.out.println(" SLA MONITORING ENABLED");
        System.out.println("====================================");
    }
}
