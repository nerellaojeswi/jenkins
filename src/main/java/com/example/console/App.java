package com.example.console;

import java.time.LocalDateTime;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" Maven + Git + Jenkins + Docker are working!");
        System.out.println("==============================================");
        System.out.println("Java version : " + System.getProperty("java.version"));
        System.out.println("OS           : " + System.getProperty("os.name"));
        System.out.println("Run time     : " + LocalDateTime.now());
        System.out.println("Hostname     : " + System.getenv().getOrDefault("HOSTNAME", "unknown"));
        System.out.println("Running in   : " + (new java.io.File("/.dockerenv").exists() ? "Docker container" : "plain JVM (not Docker)"));
        System.out.println();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Step " + i + ": 10 + " + i + " = " + add(10, i));
        }

        System.out.println();
        System.out.println("Program finished successfully.");
    }
}
