package com.bbs;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableAdminServer
@SpringBootApplication
public class BUAAbbsApplication {

    public static void main(String[] args) {
        SpringApplication.run(BUAAbbsApplication.class, args);
    }

}
