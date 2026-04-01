package com.teodo.linktree;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class LinktreeApplication {

    public static void main(String[] args) {

        SpringApplication.run(LinktreeApplication.class, args);

        System.out.println("Serverul a pornit cu succes! Baza de date este conectata.");
    }
}
