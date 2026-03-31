package com.example.quarkusjdbc;

import io.quarkus.runtime.Quarkus;

/**
 * Main application entry point for the Quarkus JDBC demo.
 * Delegates to Quarkus runtime to launch DemoRunner.
 */
public class QuarkusJdbcApplication {

    public static void main(String[] args) {
        Quarkus.run(args);
    }
}
