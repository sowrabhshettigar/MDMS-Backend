package com.mdms;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MdmsBackendApplication {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        System.setProperty(
                "DB_PASSWORD",
                dotenv.get("DB_PASSWORD", "")
        );

        System.setProperty(
                "JWT_SECRET",
                dotenv.get("JWT_SECRET", "")
        );

        SpringApplication.run(MdmsBackendApplication.class, args);
    }
}