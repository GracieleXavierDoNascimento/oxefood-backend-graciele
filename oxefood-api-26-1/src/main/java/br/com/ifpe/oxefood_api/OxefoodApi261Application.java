package br.com.ifpe.oxefood_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class OxefoodApi261Application {

    public static void main(String[] args) {
        SpringApplication.run(OxefoodApi261Application.class, args);
    }
}